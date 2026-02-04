package com.minimarket.service;

import com.minimarket.dto.StockRequestDto;
import com.minimarket.model.Market;
import com.minimarket.model.MarketStock;
import com.minimarket.model.Product;
import com.minimarket.repository.MarketRepository;
import com.minimarket.repository.MarketStockRepository;
import com.minimarket.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MarketService {

    private final MarketRepository marketRepository;
    private final MarketStockRepository stockRepository;
    private final ProductRepository productRepository;

    // --- Gestion Magasin ---
    public Market createMarket(Market market) {
        return marketRepository.save(market);
    }

    public List<Market> getAllMarkets() {
        return marketRepository.findAll();
    }

    // --- Gestion Stock ---
    public MarketStock addStock(StockRequestDto request) {
        // 1. Récupérer le Magasin
        Market market = marketRepository.findById(request.getMarketId())
                .orElseThrow(() -> new RuntimeException("Magasin introuvable"));

        // 2. Récupérer le Produit
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Produit introuvable"));

        // 3. Vérifier si le stock existe déjà pour mettre à jour, sinon créer
        Optional<MarketStock> existingStock = stockRepository.findByMarketAndProduct(market, product);

        MarketStock stock;
        if (existingStock.isPresent()) {
            stock = existingStock.get();
            stock.setQuantity(stock.getQuantity() + request.getQuantity()); // On ajoute au stock existant
        } else {
            stock = new MarketStock();
            stock.setMarket(market);
            stock.setProduct(product);
            stock.setQuantity(request.getQuantity());
            stock.setAisleLocation(request.getAisleLocation());
        }

        return stockRepository.save(stock);
    }
}