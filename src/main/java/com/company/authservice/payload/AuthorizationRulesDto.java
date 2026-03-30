package com.company.authservice.payload;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class AuthorizationRulesDto {

    private int id;

    private String action;

    private String resource;

    private ModuleFeatureDto moduleFeaturesId;

    private boolean active;

}
