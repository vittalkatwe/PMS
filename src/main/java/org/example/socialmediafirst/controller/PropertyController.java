package org.example.socialmediafirst.controller;

import org.example.socialmediafirst.entities.AppUser;
import org.example.socialmediafirst.entities.Property;
import org.example.socialmediafirst.repo.PropertyRepository;
import org.example.socialmediafirst.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Random;

@RestController
@RequestMapping("api/properties")
public class PropertyController {

    @Autowired
    private PropertyRepository propertyRepository;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private AuthController authController;


    @PostMapping
    public Property addProperty(@RequestBody Property property) {
        String subDomain=property.getPropertyName().replaceAll("\\s+", "").toLowerCase();
        Random random = new Random();
        subDomain=subDomain+"-"+random.nextInt(100000,999999);
        property.setPropertySubDomain(subDomain);
        String userEmail=authController.getUser();
        AppUser appUser=userRepo.findByEmail(userEmail).orElse(null);
        property.setOwner(appUser);
        return propertyRepository.save(property);
    }

    @GetMapping("/property/{propertyId}")
    public Property getProperty(@PathVariable long propertyId) {
        return propertyRepository.findById(propertyId).orElse(null);
    }

    @GetMapping("/user/{userId}")
    public List<Property> getProperties(@PathVariable long userId) {
        return propertyRepository.findAllByUserId(userId);
    }


}
