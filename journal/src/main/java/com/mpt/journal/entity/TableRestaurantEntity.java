package com.mpt.journal.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.List;

@Entity
@Table(name = "tables_restaurant")
public class TableRestaurantEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    @Size(min = 1, max = 20)
    @Column(nullable = false, unique = true)
    private String tableNumber;

    @Min(1)
    @Column(nullable = false)
    private Integer seats;

    @ManyToOne
    @JoinColumn(name = "hall_id")
    private HallEntity hall;

    @ManyToOne
    @JoinColumn(name = "waiter_id")
    private WaiterEntity waiter;

    @OneToMany(mappedBy = "table", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ReservationEntity> reservations;

    @Column(nullable = false)
    private boolean deleted = false;

    public TableRestaurantEntity() {}

    public TableRestaurantEntity(String tableNumber, Integer seats) {
        this.tableNumber = tableNumber;
        this.seats = seats;
    }

    // Getters & Setters

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getTableNumber() { return tableNumber; }
    public void setTableNumber(String tableNumber) { this.tableNumber = tableNumber; }

    public Integer getSeats() { return seats; }
    public void setSeats(Integer seats) { this.seats = seats; }

    public HallEntity getHall() { return hall; }
    public void setHall(HallEntity hall) { this.hall = hall; }

    public WaiterEntity getWaiter() { return waiter; }
    public void setWaiter(WaiterEntity waiter) { this.waiter = waiter; }

    public List<ReservationEntity> getReservations() { return reservations; }
    public void setReservations(List<ReservationEntity> reservations) { this.reservations = reservations; }

    public boolean isDeleted() { return deleted; }
    public void setDeleted(boolean deleted) { this.deleted = deleted; }
}