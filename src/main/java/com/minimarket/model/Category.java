package com.minimarket.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String description;

    // Auto-jointure pour les sous-catégories (Ex: Alimentaire -> Produits Laitiers)
    @ManyToOne
    @JoinColumn(name = "parent_id")
    private Category parent;
}