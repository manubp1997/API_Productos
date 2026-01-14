/*
 * En este archivo se define la interfaz del servicio para la entidad Producto,
 * incluyendo los métodos CRUD que serán implementados en la capa de servicio.
 */

package com.manubp.productos.service;

import java.util.List;

import com.manubp.productos.entity.Producto;

public interface IProducto {
	
	// CRUD
	
	// Crear o guardar un producto
	Producto save(Producto producto);
	
	// Obtener todos los productos
	List<Producto> findAll();
	
	// Obtener un producto por id
	Producto findById(Integer id);
	
	// Eliminar un producto por id
	void deleteById(Integer id);
	
	// Actualizar un producto
	Producto update(Producto producto);

}
