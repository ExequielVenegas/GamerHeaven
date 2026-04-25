package com.duoc.GamerHeaven.controller;

import com.duoc.GamerHeaven.model.Videojuego;
import com.duoc.GamerHeaven.service.VideojuegoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/videojuegos")
public class VideojuegoController {

    @Autowired
    private VideojuegoService videojuegoService;

    @PostMapping
    public ResponseEntity<Videojuego> createVideojuego(@RequestBody Videojuego videojuego) {
        Videojuego nuevo = videojuegoService.saveVideojuego(videojuego);
        return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Videojuego>> getAllVideojuegos() {
        return new ResponseEntity<>(videojuegoService.getAllVideojuegos(), null, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Videojuego> getVideojuegoById(@PathVariable int id) {
        Videojuego busca = videojuegoService.getVideojuegoById(id);
        if (busca != null) {
            return new ResponseEntity<>(busca, null, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(null, null, HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/titulo/{titulo}")
    public ResponseEntity<List<Videojuego>> getVideojuegosByTitulo(@PathVariable String titulo) {
        return new ResponseEntity<>(videojuegoService.getVideojuegosByTitulo(titulo), null, HttpStatus.OK);
    }

    @GetMapping("/plataforma/{plataforma}")
    public ResponseEntity<List<Videojuego>> getVideojuegosByPlataforma(@PathVariable String plataforma) {
        return new ResponseEntity<>(videojuegoService.getVideojuegosByPlataforma(plataforma), null, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Videojuego> updateVideojuego(@PathVariable int id, @RequestBody Videojuego detalles) throws Exception {
        Videojuego busca = videojuegoService.getVideojuegoById(id);
        if (busca != null) {
            busca = videojuegoService.updateVideojuego(id, detalles);
            return new ResponseEntity<>(busca, null, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(null, null, HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Videojuego> deleteVideojuego(@PathVariable int id) throws Exception {
        Videojuego busca = videojuegoService.getVideojuegoById(id);
        if (busca != null) {
            videojuegoService.deleteVideojuego(id);
            return new ResponseEntity<>(null, null, HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(null, null, HttpStatus.NOT_FOUND);
        }
    }
}
