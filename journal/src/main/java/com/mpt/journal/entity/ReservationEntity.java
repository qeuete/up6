package com.mpt.journal.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

@Entity
@Table(name = "reservations")
public class ReservationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "client_id")
    private ClientEntity client;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "table_id")
    private TableRestaurantEntity table;

    @Column(nullable = false)
    private LocalDateTime startTime;

    @Column(nullable = false)
    private LocalDateTime endTime;

    @Min(1)
    private int guestsCount;

    @Column(nullable = false)
    private String status = "BOOKED";

    @Column(nullable = false)
    private boolean deleted = false;

    public ReservationEntity() {}

    public ReservationEntity(ClientEntity client, TableRestaurantEntity table, LocalDateTime start, LocalDateTime end) {
        this.client = client;
        this.table = table;
        this.startTime = start;
        this.endTime = end;
    }

    // Getters & Setters

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public ClientEntity getClient() { return client; }
    public void setClient(ClientEntity client) { this.client = client; }

    public TableRestaurantEntity getTable() { return table; }
    public void setTable(TableRestaurantEntity table) { this.table = table; }

    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }

    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }

    public int getGuestsCount() { return guestsCount; }
    public void setGuestsCount(int guestsCount) { this.guestsCount = guestsCount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public boolean isDeleted() { return deleted; }
    public void setDeleted(boolean deleted) { this.deleted = deleted; }
}