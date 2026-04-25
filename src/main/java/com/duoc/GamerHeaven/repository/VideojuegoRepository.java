package com.duoc.GamerHeaven.repository;

import com.duoc.GamerHeaven.model.Videojuego;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VideojuegoRepository extends JpaRepository<Videojuego, Integer> {
    List<Videojuego> findByTitulo(String titulo);
    List<Videojuego> findByPlataforma(String plataforma);
}
