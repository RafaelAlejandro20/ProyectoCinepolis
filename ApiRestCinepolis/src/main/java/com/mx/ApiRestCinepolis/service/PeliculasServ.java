package com.mx.ApiRestCinepolis.service;

import java.util.List;

import com.mx.ApiRestCinepolis.model.Peliculas;

public interface PeliculasServ {
	public List<Peliculas> mostrarRegistros();
	
	public String guardar(Peliculas empleado);
	
	public Peliculas buscar(Integer idEmpleado);
	
	public boolean editar(Peliculas pelicula);
	
	public boolean eliminar(Integer idPelicula);
}
