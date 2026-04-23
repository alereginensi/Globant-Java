package com.example.demo.repositorios;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entidades.Imagen;

@Repository
public interface ImagenRepositorio extends JpaRepository<Imagen, UUID> {
// Aquí puedes definir métodos personalizados si es necesario, como:
// List<Imagen>
}
