package com.mpt.journal.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.List;

@Entity
@Table(name = "halls")
public class HallEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    @Size(min = 2, max = 100)
    @Column(nullable = false, unique = true)
    private String name;

    @OneToMany(mappedBy = "hall", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TableRestaurantEntity> tables;

    @Column(nullable = false)
    private boolean deleted = false;

    public HallEntity() {}

    public HallEntity(String name) {
        this.name = name;
    }

    // Getters & Setters

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public boolean isDeleted() { return deleted; }
    public void setDeleted(boolean deleted) { this.deleted = deleted; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<TableRestaurantEntity> getTables() { return tables; }

    public void setTables(List<TableRestaurantEntity> tables) {
        if (this.tables == null) {
            this.tables = tables;
        } else {
            this.tables.clear();
            if (tables != null) {
                this.tables.addAll(tables);
            }
        }
        if (this.tables != null) {
            for (TableRestaurantEntity t : this.tables) {
                t.setHall(this);
            }
        }
    }
}