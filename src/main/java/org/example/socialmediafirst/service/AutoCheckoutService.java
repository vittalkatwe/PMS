package org.example.socialmediafirst.service;

import org.example.socialmediafirst.entities.AssignedRooms;
import org.example.socialmediafirst.entities.Room;
import org.example.socialmediafirst.entities.RoomEnum.RoomStatus;
import org.example.socialmediafirst.repo.AssignedRoomsRepo;
import org.example.socialmediafirst.repo.RoomRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AutoCheckoutService {

    @Autowired
    private AssignedRoomsRepo assignedRoomsRepo;

    @Autowired
    private RoomRepo roomRepo;

    @Autowired
    private RoomInventoryService inventoryService;


    // Runs every 5 minutes
    @Scheduled(fixedRate = 5 * 60 * 1000)
    @Transactional
    public void autoCheckout() {
        LocalDateTime now = LocalDateTime.now();
        List<AssignedRooms> dueCheckouts = assignedRoomsRepo
                .findAllByCheckOutAtBeforeAndStatusTrue(now);

        for (AssignedRooms assigned : dueCheckouts) {
            Room room = assigned.getRoom();

            inventoryService.restoreAvailability(
                    room.getProperty(),
                    room.getRoomType(),
                    assigned.getCheckInAt().toLocalDate(),
                    assigned.getCheckOutAt().toLocalDate(),
                    1
            );

            room.setRoomStatus(RoomStatus.VACANT);
            roomRepo.save(room);

            assigned.setStatus(false);
            assignedRoomsRepo.save(assigned);
        }
    }
}

