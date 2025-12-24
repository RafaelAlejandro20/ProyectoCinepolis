package com.mx.ApiRestCinepolis.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.ApiRestCinepolis.model.Peliculas;
import com.mx.ApiRestCinepolis.service.PeliculasServImp;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;





@RestController
@RequestMapping(path = "api/v1")
@CrossOrigin
public class PeliculasWebService {
	@Autowired
	PeliculasServImp imp;
	
	@GetMapping("mostrar")
	public List<Peliculas> mostrar() {
		return imp.mostrarRegistros();
	}
	
	@PostMapping("guardar")
	public ResponseEntity<?> postMethodName(@RequestBody Peliculas pelicula) {
		try {
			String response = imp.guardar(pelicula);
			if(response.equals("peliculaExiste"))
				return new ResponseEntity<String>("Ese nombre ya existe",HttpStatus.OK);
			else
				return new ResponseEntity<Peliculas>(pelicula,HttpStatus.OK);
				
		} catch (Exception e) {
			return new ResponseEntity<String>("Error al guardar" + e.getMessage(),HttpStatus.OK);
		}
	}
	
	@PostMapping(path = "buscar")
	public ResponseEntity<?> buscar(@RequestBody Peliculas pelicula) {
		if(imp.buscar(pelicula.getIdPelicula()) == null)
			return new ResponseEntity<String>("No existe esa pelicula",HttpStatus.OK);
		else
			return new ResponseEntity<Peliculas>(imp.buscar(pelicula.getIdPelicula()),HttpStatus.CREATED);
	}
	
	@PutMapping(path = "editar")
	public ResponseEntity<?> editar(@RequestBody Peliculas pelicula) {
		try {
			boolean response = imp.editar(pelicula);
			if(response == false)
				return new ResponseEntity<String>("No existe ese idPelicula",HttpStatus.OK);
			else
				return new ResponseEntity<Peliculas>(pelicula,HttpStatus.CREATED);
		} catch (Exception e) {
			return new ResponseEntity<String>("Error al editar" + e.getMessage(),HttpStatus.OK);
		}
	}
	
	@PostMapping(path = "eliminar")
	public ResponseEntity<?> eliminar(@RequestBody Peliculas pelicula) {
		try {
			boolean response = imp.eliminar(pelicula.getIdPelicula());
			if(response == false)
				return new ResponseEntity<String>("No existe ese idPelicula",HttpStatus.OK);
			else
				return new ResponseEntity<String>("Eliminado correctamente",HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<String>("Error al eliminar" + e.getMessage(),HttpStatus.OK);
		}
	}
}
