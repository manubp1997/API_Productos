/*
 * En este archivo se define el repositorio para la entidad Producto,
 * utilizando Spring Data JPA para facilitar las operaciones CRUD en la base de datos.
 */

package com.manubp.productos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.manubp.productos.entity.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {
	
	

}
