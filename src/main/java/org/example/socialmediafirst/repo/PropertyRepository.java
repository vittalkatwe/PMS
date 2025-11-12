package org.example.socialmediafirst.repo;

import org.example.socialmediafirst.entities.Property;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PropertyRepository extends JpaRepository<Property, Long> {

    @Query("select p from Property p where p.owner.id=?1")
    List<Property> findAllByUserId(long userId);
}
