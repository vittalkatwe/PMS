package org.example.socialmediafirst.entities;


import jakarta.persistence.*;

import java.io.Serializable;

@Embeddable
public class FoodOptions implements Serializable {

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "available", column = @Column(name = "breakfast_available")),
            @AttributeOverride(name = "included", column = @Column(name = "breakfast_included")),
            @AttributeOverride(name = "price", column = @Column(name = "breakfast_price"))
    })
    private MealOption breakfast;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "available", column = @Column(name = "lunch_available")),
            @AttributeOverride(name = "included", column = @Column(name = "lunch_included")),
            @AttributeOverride(name = "price", column = @Column(name = "lunch_price"))
    })
    private MealOption lunch;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "available", column = @Column(name = "dinner_available")),
            @AttributeOverride(name = "included", column = @Column(name = "dinner_included")),
            @AttributeOverride(name = "price", column = @Column(name = "dinner_price"))
    })
    private MealOption dinner;

    public FoodOptions() {}

    public FoodOptions(MealOption breakfast, MealOption lunch, MealOption dinner) {
        this.breakfast = breakfast;
        this.lunch = lunch;
        this.dinner = dinner;
    }

    public MealOption getBreakfast() {
        return breakfast;
    }

    public void setBreakfast(MealOption breakfast) {
        this.breakfast = breakfast;
    }

    public MealOption getLunch() {
        return lunch;
    }

    public void setLunch(MealOption lunch) {
        this.lunch = lunch;
    }

    public MealOption getDinner() {
        return dinner;
    }

    public void setDinner(MealOption dinner) {
        this.dinner = dinner;
    }
}