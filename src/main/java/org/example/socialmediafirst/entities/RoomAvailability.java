package org.example.socialmediafirst.entities;

import jakarta.persistence.*;

import java.time.LocalDate;


@Entity
@Table(name = "room_availability", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"room_id", "date"})
})
public class RoomAvailability {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    // date for which availability is recorded
    private LocalDate date;

    private int totalRooms;        // total rooms of this type (snapshot)
    private int availableRooms;

    // link back to room
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;

    public RoomAvailability() {}

    public RoomAvailability(Long id, LocalDate date, int totalRooms, int availableRooms, Room room) {
        this.id = id;
        this.date = date;
        this.totalRooms = totalRooms;
        this.availableRooms = availableRooms;
        this.room = room;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public int getTotalRooms() {
        return totalRooms;
    }

    public void setTotalRooms(int totalRooms) {
        this.totalRooms = totalRooms;
    }

    public int getAvailableRooms() {
        return availableRooms;
    }

    public void setAvailableRooms(int availableRooms) {
        this.availableRooms = availableRooms;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }
}
