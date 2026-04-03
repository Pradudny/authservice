package com.company.authservice.service.impl;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.company.authservice.entity.AuthorizationRules;
import com.company.authservice.entity.ModuleFeature;
import com.company.authservice.entity.Team;
import com.company.authservice.entity.User;
import com.company.authservice.repository.AuthorizationRulesRepo;
import com.company.authservice.repository.ModuleFeatureRepository;
import com.company.authservice.repository.UserRepository;
import com.company.authservice.service.AuthorizationRulesService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class AuthorizationRulesImpl implements AuthorizationRulesService {

    @Autowired
    private AuthorizationRulesRepo authorizationRulesRepo;

    @Autowired
    private ModuleFeatureRepository moduleFeatureRepository;

    @Autowired
    private UserRepository userRepository;

    @Value("#{'${authservice.authorization.exceptionapis}'.split(',')}")
    private List<String> exceptionUrls;

    public String authorizeUser(String action, String resource, String authorizationHeader, String email) {

        log.info(
                "UserServiceImpl::authorizeUser::Authorizing user for action: {}, resource: {}, email: {}",
                action, resource, email);

        try {
            // System.out.println("resource before normalization: " + resource);
            // String nResponse = normalizeResource(resource);
            // System.out.println("resource after normalization: " + nResponse);
            if (exceptionUrls.contains(resource)) {
                log.info("Skipping authorization for exception url: {}", resource);
                return email;
            }

            User user = userRepository.findByEmail(email); // Check if user exists, if not throw exception

            List<Team> team = user.getTeams(); // Get user's team
            if (team != null && team.stream().anyMatch(t -> "Super Admin".equalsIgnoreCase(t.getTName()))) {
                log.info("User {} belongs to Super Admin team and is authorized without further checks", email);
                return email;
            }

            // Step 1: Get allowed features for given action + resource
            log.info("Starting authorization process for action: {}, resource: {}", action, resource);
            List<AuthorizationRules> authorizeResource = authorizationRulesRepo.findByActionAndResource(action,
                    resource);

            log.info("Completed fetching authorization rules. Number of rules found: {}", authorizeResource.size());

            Set<ModuleFeature> allowedFeatures = authorizeResource.stream()
                    .map(rule -> rule.getModuleFeaturesId())
                    .collect(Collectors.toSet());

            log.info("Extracted allowed module features. Number of unique features: {}", allowedFeatures.size());
            log.info("Allowed module features from authrules table: {}",
                    allowedFeatures.stream().map(mf -> mf.getModuleFeaturesId()).collect(Collectors.toList()));

            // Step 2: Get user's module features
            List<ModuleFeature> userModuleFeatures = moduleFeatureRepository.findByUserEmailId(email);

            log.info("Retrieved user module features for email: {}", email);
            log.info("User module features from RMF : {}",
                    userModuleFeatures.stream().map(mf -> mf.getModuleFeaturesId()).collect(Collectors.toList()));

            // Step 3: Check authorization (optimized using Set)
            boolean isAuthorized = userModuleFeatures.stream()
                    .anyMatch(feature -> allowedFeatures.contains(feature));

            // Step 4: Return result
            if (isAuthorized) {
                return email;
            }
        } catch (Exception ex) {
            log.error("UserServiceImpl::authorizeUser::Error during authorization: {}", ex.getMessage());
            throw new RuntimeException("Error during authorization");
        }
        throw new RuntimeException("User not authorized for this action and resource");
    }
}
