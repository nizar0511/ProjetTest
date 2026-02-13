package fr.doranco.ProjetTest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import fr.doranco.ProjetTest.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}

