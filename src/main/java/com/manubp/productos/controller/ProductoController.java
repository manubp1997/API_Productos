/* 
 * Este controlador gestiona las operaciones CRUD para la entidad Producto.
 * Permite crear, leer, actualizar y eliminar productos a través de endpoints RESTful.
 */
 

package com.manubp.productos.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.manubp.productos.entity.Producto;
import com.manubp.productos.service.IProducto;

@RestController
public class ProductoController {
	
	private IProducto iProducto;

	public ProductoController(IProducto producto) {
		this.iProducto = producto;
	}	
	
	// POST
	// Guardar un producto http://localhost:8080
	@PostMapping
	public Producto save(@RequestBody Producto producto) {		
		return iProducto.save(producto);
	}
	
	
	// GET
	// Obtener todos los productos http://localhost:8080
	@GetMapping
	public List<Producto> findAll() {
		return iProducto.findAll();
	}
	
	// Obtener un producto por id http://localhost:8080/{id}
	@GetMapping("/{id}")
	public Producto findById(@PathVariable Integer id) {
		return iProducto.findById(id);
	}
	
	// DELETE
	// Eliminar un producto por id http://localhost:8080/delete/{id}
	@DeleteMapping("/{idProducto}")
	public void deleteById(@PathVariable("idProducto") Integer id) {
		iProducto.deleteById(id);
	}
	
	// UPDATE
	// Actualizar un producto http://localhost:8080/update
	@PutMapping
	public Producto update(@RequestBody Producto producto) {
		return iProducto.update(producto);
	}
	
	

}
