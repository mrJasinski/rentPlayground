package com.rentPlayground.vehicle;

import jakarta.persistence.*;

@Entity
@Table(name = "vehicles")
class Vehicle
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String manufacturer;
    private String model;
    private String fuel;
    private String acriss;
    private int seats;
    private int mileage;
}
