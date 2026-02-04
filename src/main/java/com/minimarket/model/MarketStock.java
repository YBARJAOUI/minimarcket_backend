package com.minimarket.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor
@Table(uniqueConstraints = { @UniqueConstraint(columnNames = { "market_id", "product_id" }) })
public class MarketStock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "market_id", nullable = false)
    private Market market;

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    private int quantity; // Le stock réel (ex: 50)

    // Optionnel : Emplacement dans le rayon pour le préparateur
    private String aisleLocation; // ex: "Rayon 4, Etage 2"
}