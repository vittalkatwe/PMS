package org.example.socialmediafirst.entities;

import jakarta.persistence.*;
import org.example.socialmediafirst.entities.ReservationEnum.ReservationType;

import java.time.LocalDateTime;

@Entity
@Table(name = "assigned_rooms")
public class AssignedRooms {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;
    private LocalDateTime checkInAt;
    private LocalDateTime checkOutAt;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "guest_id", nullable = false)
    private Guest guest;

    private boolean status;


    @Enumerated(EnumType.STRING)
    private ReservationType reservationType;

    private String businessSource;

    public AssignedRooms() {}

    public AssignedRooms(long id, Room room, LocalDateTime checkInAt, LocalDateTime checkOutAt, Guest guest, ReservationType reservationType, String businessSource, boolean status) {
        this.id = id;
        this.room = room;
        this.checkInAt = checkInAt;
        this.checkOutAt = checkOutAt;
        this.guest = guest;
        this.reservationType = reservationType;
        this.businessSource = businessSource;
        this.status = status;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public LocalDateTime getCheckInAt() {
        return checkInAt;
    }

    public void setCheckInAt(LocalDateTime checkInAt) {
        this.checkInAt = checkInAt;
    }

    public LocalDateTime getCheckOutAt() {
        return checkOutAt;
    }

    public void setCheckOutAt(LocalDateTime checkOutAt) {
        this.checkOutAt = checkOutAt;
    }

    public Guest getGuest() {
        return guest;
    }

    public void setGuest(Guest guest) {
        this.guest = guest;
    }

    public ReservationType getReservationType() {
        return reservationType;
    }

    public void setReservationType(ReservationType reservationType) {
        this.reservationType = reservationType;
    }

    public String getBusinessSource() {
        return businessSource;
    }

    public void setBusinessSource(String businessSource) {
        this.businessSource = businessSource;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
}
