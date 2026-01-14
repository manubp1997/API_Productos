/*
 * Este archivo es parte del proyecto API REST Productos.
 * Define la entidad Producto con sus atributos y anotaciones JPA.
 * Incluye campos para el ID, nombre, detalle, precio, fecha de creación y fecha de actualización.
 */

package com.manubp.productos.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "productos")
public class Producto {
	
	// Atributos
	
	// Identificador único del producto
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	// Nombre del producto
	private String nombre;
	// Detalle o descripción del producto
	private String detalle;
	// Precio del producto
	private BigDecimal precio;
	
	// Fecha de creación del registro
	@CreationTimestamp
	private LocalDateTime fechaCreacion;
	
	// Fecha de la última actualización del registro
	@UpdateTimestamp
	private LocalDateTime fechaActualizacion;
	
	// Constructores, en este caso el constructor vacío
	public Producto() { }
	
	
	
	// Getters y Setters
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getDetalle() {
		return detalle;
	}
	public void setDetalle(String detalle) {
		this.detalle = detalle;
	}
	public BigDecimal getPrecio() {
		return precio;
	}
	public void setPrecio(BigDecimal precio) {
		this.precio = precio;
	}
	public LocalDateTime getFechaCreacion() {
		return fechaCreacion;
	}
	public void setFechaCreacion(LocalDateTime fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}
	public LocalDateTime getFechaActualizacion() {
		return fechaActualizacion;
	}
	public void setFechaActualizacion(LocalDateTime fechaActualizacion) {
		this.fechaActualizacion = fechaActualizacion;
	}
	
	

	
}
