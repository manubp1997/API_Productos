/*
 * En este archivo se implementa la lógica del servicio para la entidad Producto,
 * utilizando el repositorio para realizar operaciones CRUD en la base de datos.
 */

package com.manubp.productos.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.manubp.productos.entity.Producto;
import com.manubp.productos.repository.ProductoRepository;

// Implementación de la interfaz IProducto
@Service
public class ProductoServiceImpl implements IProducto {

	// Inyección del repositorio de Producto
	private ProductoRepository productoRepository;
	
	
	// Constructor para la inyección de dependencias
	public ProductoServiceImpl(ProductoRepository productoRepository) {
		
		this.productoRepository = productoRepository;
	}


	// CRUD
	
	// Guardar un producto
	@Override
	public Producto save(Producto producto) {
		
		return productoRepository.save(producto);
	}


	// Obtener todos los productos
	@Override
	public List<Producto> findAll() {
		return productoRepository.findAll();
	}


	// Obtener un producto por id
	@Override
	public Producto findById(Integer id) {
		return productoRepository.findById(id).get();
	}


	// Eliminar un producto por id	
	@Override
	public void deleteById(Integer id) {

		productoRepository.deleteById(id);
	}


	// Actualizar un producto
	@Override
	public Producto update(Producto producto) {
		// Obtener el producto existente de la base de datos
		Producto productoDB = productoRepository.findById(producto.getId()).get();
		// Actualizar los campos del producto existente
		productoDB.setNombre(producto.getNombre());
		productoDB.setDetalle(producto.getDetalle());
		productoDB.setPrecio(producto.getPrecio());
		
		return productoRepository.save(productoDB);
	}

}
