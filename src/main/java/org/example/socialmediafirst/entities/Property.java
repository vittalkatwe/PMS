package org.example.socialmediafirst.entities;

import jakarta.persistence.*;
import org.example.socialmediafirst.entities.PropertyEnum.Amenities;
import org.example.socialmediafirst.entities.PropertyEnum.Currency;
import org.example.socialmediafirst.entities.PropertyEnum.StayType;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "property", indexes = {
        @Index(columnList = "propertySubDomain")
})
public class Property {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String propertyName;

    // Example: Amenities, StayType, Currency assumed to be enums or separate classes
    @Enumerated(EnumType.STRING)
    private Amenities amenities;

    @Enumerated(EnumType.STRING)
    private StayType stayType;

    @Column(length = 2000)
    private String description;

    @Enumerated(EnumType.STRING)
    private Currency currency;

    private String fullAddress;

    private String pinCode;

    private String state;

    private String country;

    private String propertySubDomain;

    // Owner: many properties -> one user
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id")
    private AppUser owner;

    // Rooms belong to property
    @OneToMany(
            mappedBy = "property",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY
    )
    private List<Room> rooms = new ArrayList<>();

    public Property() {}


    public Property(Long id, String propertyName, Amenities amenities, StayType stayType, String description, Currency currency, String fullAddress, String pinCode, String state, String country, String propertySubDomain, AppUser owner, List<Room> rooms) {
        this.id = id;
        this.propertyName = propertyName;
        this.amenities = amenities;
        this.stayType = stayType;
        this.description = description;
        this.currency = currency;
        this.fullAddress = fullAddress;
        this.pinCode = pinCode;
        this.state = state;
        this.country = country;
        this.propertySubDomain = propertySubDomain;
        this.owner = owner;
        this.rooms = rooms;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPropertyName() {
        return propertyName;
    }

    public void setPropertyName(String propertyName) {
        this.propertyName = propertyName;
    }

    public Amenities getAmenities() {
        return amenities;
    }

    public void setAmenities(Amenities amenities) {
        this.amenities = amenities;
    }

    public StayType getStayType() {
        return stayType;
    }

    public void setStayType(StayType stayType) {
        this.stayType = stayType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Currency getCurrency() {
        return currency;
    }

    public void setCurrency(Currency currency) {
        this.currency = currency;
    }

    public String getFullAddress() {
        return fullAddress;
    }

    public void setFullAddress(String fullAddress) {
        this.fullAddress = fullAddress;
    }

    public String getPinCode() {
        return pinCode;
    }

    public void setPinCode(String pinCode) {
        this.pinCode = pinCode;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getPropertySubDomain() {
        return propertySubDomain;
    }

    public void setPropertySubDomain(String propertySubDomain) {
        this.propertySubDomain = propertySubDomain;
    }

    public AppUser getOwner() {
        return owner;
    }

    public void setOwner(AppUser owner) {
        this.owner = owner;
    }

    public List<Room> getRooms() {
        return rooms;
    }

    public void setRooms(List<Room> rooms) {
        this.rooms = rooms;
    }
}
