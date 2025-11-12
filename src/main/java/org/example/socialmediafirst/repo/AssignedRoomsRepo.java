package org.example.socialmediafirst.repo;

import org.example.socialmediafirst.entities.AssignedRooms;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AssignedRoomsRepo extends JpaRepository<AssignedRooms, Long> {
    List<AssignedRooms> findAllByCheckOutAtBeforeAndStatusTrue(LocalDateTime now);
}
