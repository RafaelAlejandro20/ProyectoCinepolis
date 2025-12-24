package com.mx.ApiRestCinepolis.service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.ApiRestCinepolis.dao.PeliculasDao;
import com.mx.ApiRestCinepolis.model.Peliculas;

@Service
public class PeliculasServImp implements PeliculasServ{

	@Autowired
	PeliculasDao peliculasDao;
	
	@Transactional(readOnly = true)
	@Override
	public List<Peliculas> mostrarRegistros() {
		// TODO Auto-generated method stub
		List<Peliculas> registroTabla = peliculasDao.findAll();
		return registroTabla;
	}

	@Override
	public String guardar(Peliculas pelicula) {
		for (Peliculas e : mostrarRegistros()) {
			if(e.getNombre().equals(pelicula.getNombre())) {
				return "peliculaExiste";
			}
		}
		peliculasDao.save(pelicula);
		return "guardado";
	}

	@Transactional(readOnly = true)
	@Override
	public Peliculas buscar(Integer idPelicula) {
		return peliculasDao.findById(idPelicula).orElse(null);
	}

	@Transactional
	@Override
	public boolean editar(Peliculas pelicula) {
		if(buscar(pelicula.getIdPelicula()) == null)
			return false;
		else {
			peliculasDao.save(pelicula);
			return true;
		}
	}

	@Override
	public boolean eliminar(Integer idPelicula) {
		if(buscar(idPelicula) == null)
			return false;
		else {
			peliculasDao.deleteById(idPelicula);
			return true;
		}
	}
	
}
