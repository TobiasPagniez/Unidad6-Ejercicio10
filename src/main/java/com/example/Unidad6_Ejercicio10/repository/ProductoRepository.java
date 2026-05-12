package com.example.Unidad6_Ejercicio10.repository;

import org.springframework.data.repository.CrudRepository;

import com.example.Unidad6_Ejercicio10.entities.Producto;

public interface ProductoRepository extends CrudRepository<Producto, Long> {
}