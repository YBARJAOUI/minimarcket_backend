package com.minimarket.service;

import com.minimarket.model.Product;
import com.minimarket.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    // Récupérer tous les produits
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Récupérer un seul produit (ou erreur si absent)
    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit introuvable avec l'ID : " + id));
    }

    // Sauvegarder un produit
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    // Supprimer un produit
    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Impossible de supprimer : Produit introuvable avec l'ID " + id);
        }
        productRepository.deleteById(id);
    }
}