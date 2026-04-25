package com.duoc.GamerHeaven.service;

import com.duoc.GamerHeaven.model.Videojuego;
import com.duoc.GamerHeaven.repository.VideojuegoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VideojuegoService {

    @Autowired
    VideojuegoRepository videojuegoRepository;

    public Videojuego saveVideojuego(Videojuego videojuego) {
        return videojuegoRepository.save(videojuego);
    }

    public List<Videojuego> getAllVideojuegos() {
        try {
            return videojuegoRepository.findAll();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    public Videojuego getVideojuegoById(int id) {
        try {
            return videojuegoRepository.findById(id).get();
        } catch (Exception e) {
            return null;
        }
    }

    public List<Videojuego> getVideojuegosByTitulo(String titulo) {
        return videojuegoRepository.findByTitulo(titulo);
    }

    public List<Videojuego> getVideojuegosByPlataforma(String plataforma) {
        return videojuegoRepository.findByPlataforma(plataforma);
    }

    public Videojuego updateVideojuego(int id, Videojuego detalles) throws Exception {
        Videojuego videojuego = videojuegoRepository.findById(id).get();
        videojuego.setTitulo(detalles.getTitulo());
        videojuego.setPrecio(detalles.getPrecio());
        videojuego.setPlataforma(detalles.getPlataforma());
        videojuego.setDisponibilidad(detalles.isDisponibilidad());
        return videojuegoRepository.save(videojuego);
    }

    public void deleteVideojuego(int id) throws Exception {
        videojuegoRepository.deleteById(id);
    }
}
