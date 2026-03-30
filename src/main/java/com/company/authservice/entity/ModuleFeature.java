package com.company.authservice.entity;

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

@Entity
@Table(name = "module_features")
@Data
@RequiredArgsConstructor
public class ModuleFeature {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int moduleFeaturesId;

    @ManyToOne
    @JoinColumn(name = "feature_id")
    private Feature featureId;

    @ManyToOne
    @JoinColumn(name = "module_id")
    private Module moduleId;

    @Column
    private String createdBy;

    @Column
    private String modifiedBy;

    @Column
    private String createdDate;

    @Column
    private String modifiedDate;
}