package com.mpt.journal.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.List;

@Entity
@Table(name = "waiters")
public class WaiterEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    @Size(min = 3, max = 150)
    @Column(nullable = false, unique = true)
    private String fullName;

    @OneToMany(mappedBy = "waiter", cascade = CascadeType.ALL, orphanRemoval = false)
    private List<TableRestaurantEntity> tables;

    @Column(nullable = false)
    private boolean deleted = false;

    public WaiterEntity() {}

    public WaiterEntity(String fullName) {
        this.fullName = fullName;
    }

    // Getters & Setters

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public List<TableRestaurantEntity> getTables() { return tables; }
    public void setTables(List<TableRestaurantEntity> tables) { this.tables = tables; }

    public boolean isDeleted() { return deleted; }
    public void setDeleted(boolean deleted) { this.deleted = deleted; }
}