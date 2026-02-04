package com.minimarket.controller;

import com.minimarket.dto.ApiResponse;
import com.minimarket.dto.StockRequestDto;
import com.minimarket.model.Market;
import com.minimarket.model.MarketStock;
import com.minimarket.service.MarketService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/markets")
@RequiredArgsConstructor
public class MarketController {

    private final MarketService marketService;

    // Créer un magasin
    @PostMapping
    public ResponseEntity<ApiResponse<Market>> createMarket(@RequestBody Market market) {
        return ResponseEntity.ok(ApiResponse.success(marketService.createMarket(market), "Magasin créé"));
    }

    // Lister les magasins
    @GetMapping
    public ResponseEntity<ApiResponse<List<Market>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(marketService.getAllMarkets(), "Liste des magasins"));
    }

    // Ajouter du stock (Endpoint spécial)
    @PostMapping("/stock")
    public ResponseEntity<ApiResponse<MarketStock>> addStock(@RequestBody StockRequestDto request) {
        MarketStock stock = marketService.addStock(request);
        return ResponseEntity.ok(ApiResponse.success(stock, "Stock mis à jour avec succès"));
    }
}