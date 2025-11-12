package org.example.socialmediafirst.controller;

import org.example.socialmediafirst.entities.AppUser;
import org.example.socialmediafirst.entities.AssignedRooms;
import org.example.socialmediafirst.entities.Property;
import org.example.socialmediafirst.entities.Room;
import org.example.socialmediafirst.entities.RoomEnum.RoomStatus;
import org.example.socialmediafirst.entities.dto.reservation.ReservationDto;
import org.example.socialmediafirst.entities.dto.room.AddRoomDto;
import org.example.socialmediafirst.repo.AssignedRoomsRepo;
import org.example.socialmediafirst.repo.RoomRepo;
import org.example.socialmediafirst.service.RoomInventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("api/rooms")
public class RoomController {

    @Autowired
    private RoomRepo roomRepo;

    @Autowired
    private PropertyController propertyController;

    @Autowired
    private AssignedRoomsRepo assignedRoomsRepo;

    @Autowired
    private AuthController authController;

    @Autowired
    private RoomInventoryService inventoryService;

    @PostMapping
    public ResponseEntity<Room> addRoom(@RequestBody AddRoomDto addRoom) {
        Room room = addRoom.getRoom();
        Long propertyId=addRoom.getPropertyId();
        Property property=propertyController.getProperty(propertyId);
        room.setProperty(property);
        room.setRoomStatus(RoomStatus.VACANT);
        return ResponseEntity.ok(roomRepo.save(room));
    }

    @GetMapping
    public ResponseEntity<List<Room>> getRooms(long id) {
        return ResponseEntity.ok(roomRepo.getRoomsByPropertyId(id));
    }

    @PostMapping("assign/{roomId}/checkindate/{checkInDate}")
    public ResponseEntity<AssignedRooms> checkInDate(
            @PathVariable Long roomId,
            @PathVariable LocalDateTime checkInDate,
            @RequestBody ReservationDto reservationDto) {

        if (checkInDate.isBefore(LocalDateTime.now())) {
            return ResponseEntity.badRequest().body(null);
        }
        if (checkInDate.isAfter(reservationDto.getCheckOutDate())) {
            return ResponseEntity.badRequest().body(null);
        }

        Room room = roomRepo.getRoomById(roomId);
        if (room.getRoomStatus() != RoomStatus.VACANT) {
            return ResponseEntity.badRequest().body(null);
        }

        AssignedRooms assignedRoom = new AssignedRooms();
        assignedRoom.setRoom(room);
        assignedRoom.setCheckInAt(checkInDate);
        assignedRoom.setCheckOutAt(reservationDto.getCheckOutDate());
        assignedRoom.setBusinessSource(reservationDto.getBusinessSource());
        assignedRoom.setGuest(reservationDto.getGuest());
        assignedRoom.setReservationType(reservationDto.getReservationType());
        assignedRoom.setStatus(true);

        AssignedRooms saved = assignedRoomsRepo.save(assignedRoom);

        try {
            inventoryService.reduceAvailability(
                    room.getProperty(),
                    room.getRoomType(),
                    checkInDate.toLocalDate(),
                    reservationDto.getCheckOutDate().toLocalDate(),
                    1
            );
        } catch (Exception e) {
            assignedRoomsRepo.delete(saved);
            return ResponseEntity.status(HttpStatus.CONFLICT).body(null);
        }

        room.setRoomStatus(RoomStatus.OCCUPIED);
        roomRepo.save(room);

        return ResponseEntity.ok(saved);
    }

}
