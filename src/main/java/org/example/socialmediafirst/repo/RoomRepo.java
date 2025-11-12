package org.example.socialmediafirst.repo;

import org.example.socialmediafirst.entities.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoomRepo extends JpaRepository<Room, Long> {

    @Query("select r from Room r where r.property.id=?1")
    List<Room> getRoomsByPropertyId(long id);

    Room getRoomById(Long id);
}
