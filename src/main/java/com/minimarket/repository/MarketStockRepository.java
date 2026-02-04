package com.minimarket.repository;

import com.minimarket.model.MarketStock;
import com.minimarket.model.Market;
import com.minimarket.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface MarketStockRepository extends JpaRepository<MarketStock, Long> {
    Optional<MarketStock> findByMarketAndProduct(Market market, Product product);
}