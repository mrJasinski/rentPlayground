package com.rentPlayground.customer;

import jakarta.persistence.*;

@Entity
@Table(name = "customers")
class Customer
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String firstName;
    private String lastName;
    
}
