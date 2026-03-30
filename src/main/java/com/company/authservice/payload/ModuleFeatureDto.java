package com.company.authservice.payload;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class ModuleFeatureDto {

    private int moduleFeaturesId;

    private FeatureDto featureId;

    private ModuleDto moduleId;

    private String createdBy;

    private String modifiedBy;

    private String createdDate;

    private String modifiedDate;
}
