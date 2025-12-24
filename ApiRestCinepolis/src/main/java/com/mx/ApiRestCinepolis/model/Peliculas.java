package com.mx.ApiRestCinepolis.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Peliculas {
	@Id //ES EL IDENTIFICADOR UNICO - SIEMPRE VA
	@GeneratedValue(strategy = GenerationType.IDENTITY)//SOLAMENTE SE PONE SI EL ID ES AUTOINCREMENTABLE
	@Column(name = "ID_PELICULA",columnDefinition = "NUMBER", nullable = false)
	private Integer idPelicula;
	
	@Column(name="NOMBRE", columnDefinition = "VARCHAR2(100)", nullable = false)
	private String nombre;
	
	@Column(name="PRECIO", columnDefinition = "NUMBER(8,2)", nullable = false)
	private float precio;
	
	@Column(name="STOCK", columnDefinition = "NUMBER", nullable = false)
	private Integer stock;
	
	@Column(name="FECHA_LANZAMIENTO", columnDefinition = "DATE", nullable = false)
	private LocalDate fecha;
}
