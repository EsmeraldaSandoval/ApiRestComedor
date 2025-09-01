package com.mx.ApiRestComedor.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.ApiRestComedor.service.MeserosServImp;
import com.mx.ApiRestComedor.Entity.Meseros;

@RestController
@RequestMapping (path = "WsMeseros")
@CrossOrigin
public class WebServiceMeseros {
	
	@Autowired
	MeserosServImp meserosServImp;
	
	//http://localhost:9000/WsMeseros/mostar
	@GetMapping (path = "mostar")
	public List<Meseros> mostrar()
	{
		return meserosServImp.mostrar();
	}
	
	//guardar
	//http://localhost:9000/WsMeseros/guardar
	@PostMapping (path = "guardar")
	public ResponseEntity<?> guardar (@RequestBody Meseros mesero)
	{
		String response = meserosServImp.guardar(mesero);
		
		if(response.equals("IdExistente"))
		{
			return new ResponseEntity<String>("No se puede guardar, Id existente", HttpStatus.OK);
		}else if (response.equals("NombreExistente"))
		{
			return new ResponseEntity<String>("Mesero existente",HttpStatus.OK);
		}else
		{
			return new ResponseEntity<Meseros>(mesero,HttpStatus.CREATED);
		}
	}
	
	//buscar
	//http://localhost:9000/WsMeseros/buscar
	@PostMapping (path = "buscar")
	public Meseros buscarId (@RequestBody Meseros mesero) {
		return meserosServImp.buscarId(mesero.getId());
	}
	
	//editar
	//http://localhost:9000/WsMeseros/editar
	@PutMapping (path = "editar")
	public ResponseEntity<?> editar (@RequestBody Meseros mesero)
	{
		boolean response = meserosServImp.editar(mesero);
		
		if(response == false)
		{
			return new ResponseEntity<String>("No existe ese registro", HttpStatus.OK);
		}else
		{
			return new ResponseEntity<Meseros>(mesero, HttpStatus.CREATED);
		}
	}
	
	//eliminar
	//http://localhost:9000/WsMeseros/eliminar
	@PostMapping(path ="eliminar")
	public ResponseEntity<String> eliminar (@RequestBody Meseros mesero)
	{
		boolean response = meserosServImp.eliminar(mesero.getId());
		if (response == false) 
			return new ResponseEntity<String>("No existe ese registro",HttpStatus.OK);
		else
			return new ResponseEntity<String>("Eliminado correctamente",HttpStatus.OK);
	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
