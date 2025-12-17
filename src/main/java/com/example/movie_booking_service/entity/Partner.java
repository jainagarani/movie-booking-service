package com.example.movie_booking_service.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="partners")
@Getter
@Setter
public class Partner {
    @Id
    @GeneratedValue
    private Long id;
    private String name;
    private String email;
    private String contactNumber;
    private String status;

}
