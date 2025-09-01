package com.mx.ApiRestComedor.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.ApiRestComedor.repository.MeserosRepository;
import com.mx.ApiRestComedor.Entity.Mesas;
import com.mx.ApiRestComedor.Entity.Meseros;


@Service
public class MeserosServImp {
	
	@Autowired
	MeserosRepository meserosRepo;
	
	//mostrar la tabla
	@Transactional (readOnly = true)
	public List<Meseros> mostrar()
	{
		List<Meseros> regiBd = meserosRepo.findAll();
		
		return regiBd;
	}
	
	//GUARDAR(VALIDAR QUE EL ID Y NOMBRE COMPLETO NO SE REPITA)
	@Transactional
	public String guardar (Meseros mesero)
	{
		String respuesta = "guardado";
		boolean bandera = false;
		
		for (Meseros m : meserosRepo.findAll())
		{
			if (m.getId().equals(mesero.getId())) {
				respuesta = "IdExistente";
				bandera = true;
				break;	
			}else if (
				    m.getNombre().equalsIgnoreCase(mesero.getNombre()) &&
				    m.getApp().equalsIgnoreCase(mesero.getApp()) &&
				    (
				        (m.getApm() == null && mesero.getApm() == null) || 
				        (m.getApm() != null && m.getApm().equalsIgnoreCase(mesero.getApm()))
				    )
				)
			{
				respuesta = "NombreExistente";
	            bandera = true;
	            break;
			}
		}
		if (bandera == false ) {
			meserosRepo.save(mesero);
		}
			
		return respuesta;
		
			
		
	}
    //BUSCARXID
	@Transactional (readOnly = true)
	public Meseros buscarId (Integer id)
	{
		Meseros encontrado = meserosRepo.findById(id).orElse(null);
		
		return encontrado;
	}
	
    //EDITAR(VALIDAR QUE EL ID EXISTA, PARA PODER EDITAR)
	@Transactional
	public boolean editar (Meseros mesero)
	{
		if(buscarId(mesero.getId()) != null) {
			meserosRepo.save(mesero);
			return true;
		}else
		{
			return false;
		}
	}
	
    //ELIMINAR(VALIDAR QUE EL ID EXISTA, PARA PODER ELIMINAR)
	@Transactional
	public boolean eliminar(Integer id)
	{
		if (buscarId(id)==null)
		return false;
		else
			meserosRepo.deleteById(id);
		return true;
	}
}
