package org.example.socialmediafirst.service;

import jakarta.transaction.Transactional;
import org.example.socialmediafirst.entities.Property;
import org.example.socialmediafirst.entities.RoomEnum.RoomType;
import org.example.socialmediafirst.entities.RoomInventory;
import org.example.socialmediafirst.repo.RoomInventoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class RoomInventoryService {

    @Autowired
    private RoomInventoryRepo roomInventoryRepo;

    @Transactional
    public void reduceAvailability(Property property, RoomType roomType,
                                   LocalDate checkIn, LocalDate checkOut, int roomsBooked) {
        List<RoomInventory> inventories = roomInventoryRepo
                .findByPropertyAndRoomTypeAndDateBetween(property, roomType, checkIn, checkOut.minusDays(1));

        for (RoomInventory inv : inventories) {
            if (inv.getAvailableRooms() < roomsBooked) {
                throw new RuntimeException("Not enough rooms available on " + inv.getDate());
            }
            inv.setAvailableRooms(inv.getAvailableRooms() - roomsBooked);
        }

        roomInventoryRepo.saveAll(inventories);
    }

    @Transactional
    public void restoreAvailability(Property property, RoomType roomType,
                                    LocalDate checkIn, LocalDate checkOut, int roomsFreed) {
        List<RoomInventory> inventories = roomInventoryRepo
                .findByPropertyAndRoomTypeAndDateBetween(property, roomType, checkIn, checkOut.minusDays(1));

        for (RoomInventory inv : inventories) {
            inv.setAvailableRooms(inv.getAvailableRooms() + roomsFreed);
        }

        roomInventoryRepo.saveAll(inventories);
    }


}
