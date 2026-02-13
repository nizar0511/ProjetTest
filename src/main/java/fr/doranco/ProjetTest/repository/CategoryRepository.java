package fr.doranco.ProjetTest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import fr.doranco.ProjetTest.model.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
}