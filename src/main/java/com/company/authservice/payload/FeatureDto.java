package com.company.authservice.payload;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class FeatureDto {

	private int moduleFeaturesId;

	private FeatureDto featureId;

	private ModuleDto moduleId;

	private String createdBy;

	private String modifiedBy;

	private String createdDate;

	private String modifiedDate;

}
