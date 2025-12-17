package com.example.movie_booking_service.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="screens")
@Getter
@Setter
public class Screen {
    @Id
    @GeneratedValue
    private Long id;

    private String name;

    @ManyToOne
    private Theatre theatre;
}
