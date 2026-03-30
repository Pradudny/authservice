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
@Table(name = "roles")
@Data
@RequiredArgsConstructor
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int roleId;

    @Column
    private String roleName;

    @Column
    private String roleDiscription;

    @ManyToOne
    @JoinColumn(name = "module_id")
    private Module moduleId;

    @Column
    private String createdBy;

    @Column
    private String createdDate;

    @Column
    private String ModifiedBy;

    @Column
    private String ModifiedDate;
}