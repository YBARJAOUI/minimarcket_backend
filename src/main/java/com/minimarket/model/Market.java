package com.minimarket.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor
public class Market {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name; // ex: "Marjane Hamria"
    private String city; // ex: "Meknès"
    private String address;
    private Boolean isActive = true;
}