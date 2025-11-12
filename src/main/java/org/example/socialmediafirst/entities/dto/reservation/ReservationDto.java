package org.example.socialmediafirst.entities.dto.reservation;

import org.example.socialmediafirst.entities.Guest;
import org.example.socialmediafirst.entities.ReservationEnum.ReservationType;
import org.example.socialmediafirst.entities.Room;

import java.time.LocalDateTime;

public class ReservationDto {
    private LocalDateTime checkOutDate;
    private Guest guest;
    private String businessSource;
    private ReservationType reservationType;

    public LocalDateTime getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(LocalDateTime checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    public Guest getGuest() {
        return guest;
    }

    public void setGuest(Guest guest) {
        this.guest = guest;
    }

    public String getBusinessSource() {
        return businessSource;
    }

    public void setBusinessSource(String businessSource) {
        this.businessSource = businessSource;
    }

    public ReservationType getReservationType() {
        return reservationType;
    }

    public void setReservationType(ReservationType reservationType) {
        this.reservationType = reservationType;
    }
}
