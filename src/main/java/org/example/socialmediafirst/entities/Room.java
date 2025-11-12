package org.example.socialmediafirst.entities;

import jakarta.persistence.*;
import org.example.socialmediafirst.entities.PropertyEnum.Amenities;
import org.example.socialmediafirst.entities.RoomEnum.BedType;
import org.example.socialmediafirst.entities.RoomEnum.RoomStatus;
import org.example.socialmediafirst.entities.RoomEnum.RoomType;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Entity
@Table(name = "room")
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String roomName;

    @Enumerated(EnumType.STRING)
    private RoomType roomType;

    @Enumerated(EnumType.STRING)
    private BedType bedType;

    // If Amenities is complex, change accordingly; assumed enum here
    @Enumerated(EnumType.STRING)
    private Amenities amenities;

    private int maxCapacity;

    // store guestCount -> price mapping in separate table room_price_per_guest
    @ElementCollection
    @CollectionTable(
            name = "room_price_per_guest",
            joinColumns = @JoinColumn(name = "room_id")
    )
    @MapKeyColumn(name = "guest_count")
    @Column(name = "price")
    private Map<Integer, Double> pricePerGuest = new HashMap<>();

    @Enumerated(EnumType.STRING)
    private RoomStatus roomStatus;

    // embedded object stored inline
    @Embedded
    private FoodOptions foodOptions;

    private double childPrice;

    private int totalRooms; // total number of rooms of this type in this property

    // Availability entries for this room
    @OneToMany(
            mappedBy = "room",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY
    )
    private List<RoomAvailability> availabilityList = new ArrayList<>();

    // Back-reference to Property
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "property_id")
    private Property property;

    public Room() {}

    public Room(Long id, String roomName, RoomType roomType, BedType bedType, Amenities amenities, int maxCapacity, Map<Integer, Double> pricePerGuest, FoodOptions foodOptions, double childPrice, int totalRooms, List<RoomAvailability> availabilityList, Property property, RoomStatus roomStatus) {

        this.id = id;
        this.roomName = roomName;
        this.roomType = roomType;
        this.bedType = bedType;
        this.amenities = amenities;
        this.maxCapacity = maxCapacity;
        this.pricePerGuest = pricePerGuest;
        this.foodOptions = foodOptions;
        this.childPrice = childPrice;
        this.totalRooms = totalRooms;
        this.availabilityList = availabilityList;
        this.property = property;
        this.roomStatus = roomStatus;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public RoomType getRoomType() {
        return roomType;
    }

    public void setRoomType(RoomType roomType) {
        this.roomType = roomType;
    }

    public BedType getBedType() {
        return bedType;
    }

    public void setBedType(BedType bedType) {
        this.bedType = bedType;
    }

    public Amenities getAmenities() {
        return amenities;
    }

    public void setAmenities(Amenities amenities) {
        this.amenities = amenities;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public void setMaxCapacity(int maxCapacity) {
        this.maxCapacity = maxCapacity;
    }

    public Map<Integer, Double> getPricePerGuest() {
        return pricePerGuest;
    }

    public void setPricePerGuest(Map<Integer, Double> pricePerGuest) {
        this.pricePerGuest = pricePerGuest;
    }

    public FoodOptions getFoodOptions() {
        return foodOptions;
    }

    public void setFoodOptions(FoodOptions foodOptions) {
        this.foodOptions = foodOptions;
    }

    public double getChildPrice() {
        return childPrice;
    }

    public void setChildPrice(double childPrice) {
        this.childPrice = childPrice;
    }

    public List<RoomAvailability> getAvailabilityList() {
        return availabilityList;
    }

    public void setAvailabilityList(List<RoomAvailability> availabilityList) {
        this.availabilityList = availabilityList;
    }

    public int getTotalRooms() {
        return totalRooms;
    }

    public void setTotalRooms(int totalRooms) {
        this.totalRooms = totalRooms;
    }

    public Property getProperty() {
        return property;
    }

    public void setProperty(Property property) {
        this.property = property;
    }

    public RoomStatus getRoomStatus() {
        return roomStatus;
    }

    public void setRoomStatus(RoomStatus roomStatus) {
        this.roomStatus = roomStatus;
    }
}
