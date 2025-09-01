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

import com.mx.ApiRestComedor.Entity.Mesas;
import com.mx.ApiRestComedor.service.MesasServImp;


@RestController
@RequestMapping(path = "WsMesas")
@CrossOrigin
public class WsMesas {
	
	@Autowired
	MesasServImp mesasServImp;
	
	//mostrar
	//http://localhost:9000/WsMesas/mostrar
	@GetMapping(path = "mostrar")
	public List<Mesas> mostrar ()
	{
		return mesasServImp.mostrar();
	}
	
	//guardar
	//http://localhost:9000/WsMesas/guardar
	@PostMapping(path = "guardar")
	public ResponseEntity<?> guardar (@RequestBody Mesas mesas)
	{
		String response = mesasServImp.guardar(mesas);
			
		if (response.equals("idMesaExiste")) 
			return new ResponseEntity<String>("No se puede guardar, mesa existente",HttpStatus.OK);
		else if(response.equals("numeroExistente"))
			return new ResponseEntity<String>("No se puede gurdar, numero de mesa existente",HttpStatus.OK);
		else if(response.equals("idMeseroNoExiste"))
			return new ResponseEntity<String>("No se puede guardar, idMesero no existe",HttpStatus.OK);
		else
			return new ResponseEntity<Mesas>(mesas,HttpStatus.CREATED);
	}
	
	//editar
	//http://localhost:9000/WsMesas/editar
	@PutMapping(path = "editar")
	public ResponseEntity<?> editar(@RequestBody Mesas mesas)
	{
		String response = mesasServImp.editar(mesas);
		if (response.equals("idMesaNoExiste")) 
			return new ResponseEntity<String>("No se puede editar, idMesa no existe",HttpStatus.OK);
		else if(response.equals("idMeseroNoExiste"))
			return new ResponseEntity<String>("No se puede editar, idMesero no existe",HttpStatus.OK);
		else
			return new ResponseEntity<Mesas>(mesas,HttpStatus.CREATED);
	}
	
	//eliminar
	//http://localhost:9000/WsMesas/eliminar
	@PostMapping(path ="eliminar")
	public ResponseEntity<String> eliminar (@RequestBody Mesas mesas)
	{
		boolean response = mesasServImp.eliminar(mesas.getId());
		
		if (response==false) 
			return new ResponseEntity<String>("No se puede eliminar",HttpStatus.OK);
		else
			return new ResponseEntity<String>("Eliminado con exito",HttpStatus.OK);
	}
	

}
