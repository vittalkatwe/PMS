package org.example.socialmediafirst.repo;

import org.example.socialmediafirst.entities.Property;
import org.example.socialmediafirst.entities.RoomEnum.RoomType;
import org.example.socialmediafirst.entities.RoomInventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface RoomInventoryRepo extends JpaRepository<RoomInventory, Long> {

    List<RoomInventory> findByPropertyAndRoomTypeAndDateBetween(
            Property property,
            RoomType roomType,
            LocalDate startDate,
            LocalDate endDate
    );

    Optional<RoomInventory> findByPropertyAndRoomTypeAndDate(Property property, RoomType roomType, LocalDate date);

}
