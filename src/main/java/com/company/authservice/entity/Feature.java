package com.company.authservice.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name = "features")
@Data
@RequiredArgsConstructor
public class Feature {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int featureId;

    @Column
    private String featureName;

    @Column
    private String featureDesc;

    @Column
    private String createdBy;

    @Column
    private String modifiedBy;

    @Column
    private String createdDate;

    @Column
    private String modifiedDate;
    @Column
    private String featureGroup;
}