package org.example.socialmediafirst.entities.dto.room;

import org.example.socialmediafirst.entities.Room;

public class AddRoomDto {
    private Long propertyId;
    private Room room;

    public Long getPropertyId() {
        return propertyId;
    }

    public void setPropertyId(Long propertyId) {
        this.propertyId = propertyId;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }
}
