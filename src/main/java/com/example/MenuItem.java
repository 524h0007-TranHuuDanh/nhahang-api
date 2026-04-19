package com.example;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;

@Entity
public class MenuItem extends PanacheEntity {
    public String restaurantId; 
    public String dishName;     
    public double price;        
}