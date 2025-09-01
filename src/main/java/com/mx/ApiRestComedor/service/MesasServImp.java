package com.mx.ApiRestComedor.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.ApiRestComedor.Entity.Mesas;
import com.mx.ApiRestComedor.Entity.Meseros;
import com.mx.ApiRestComedor.repository.MesasRepository;
import com.mx.ApiRestComedor.repository.MeserosRepository;

@Service
public class MesasServImp {

	@Autowired
	MesasRepository mesasRepo;
	
	@Autowired
	MeserosRepository meserosRepo;
	
	//LISTAR
	@Transactional (readOnly = true)
	public List<Mesas> mostrar (){
		return ((List<Mesas>) mesasRepo.findAll());
	}
	
    //GUARDAR(VALIDAR QUE EL ID_MESA Y NUM_MESA NO SE REPITA, ID_MESERO EXISTA)
	@Transactional
	public String guardar (Mesas mesa)
	{
		
		String respuesta = "guardado";
		boolean banderaMesero = false;
		boolean banderaMesas = false;
		
	for (Meseros m: meserosRepo.findAll())
	{
		if (m.getId().equals(mesa.getMesero().getId())) {
				banderaMesero = true;
				
		for (Mesas mes: mesasRepo.findAll()) 
		{
			if (mes.getId().equals(mesa.getId()))
				{
					respuesta ="idMesaExiste";
					banderaMesas = true;
					break;
				}else if (mes.getNumMesas().equals(mesa.getId()))
					{
					respuesta = "numeroExistente";
					banderaMesas = true;
					break;
					}
		}
		
		break;
		}
	}
		if (banderaMesero == false ) {
			respuesta="idMeseroNoExiste";
			banderaMesas= true;
		}else if (banderaMesas == false)
			mesasRepo.save(mesa);
		
		return respuesta;
}
    //BUSCARXID
	@Transactional (readOnly = true)
	public Mesas buscarId (Integer id)
	{
		return mesasRepo.findById(id).orElse(null);
	}
	
    //EDITAR(VALIDAR QUE EL ID_MESA EXISTA Y ID_MESERO EXISTA, PARA PODER EDITAR)
	@Transactional
	public String editar (Mesas mesas)
	{
		Meseros meseroEnco =meserosRepo.findById(mesas.getMesero().getId()).orElse(null);
		Mesas mesasEnco = buscarId(mesas.getId());
			
		if(meseroEnco !=null)
		{
			if(mesasEnco !=null)
			{
				mesasRepo.save(mesas);
				return "editado";
			}else
				return "idMesaNoExiste";
		}else
			return "idMeseroNoExiste";
		}
    //ELIMINAR(VALIDAR QUE EL ID_MESA EXISTA, PARA PODER ELIMINAR)
	@Transactional
	public boolean eliminar (Integer id)
	{
		Mesas mesasEnco = buscarId(id);
		
		if (mesasEnco != null) 
		{
			mesasRepo.delete(mesasEnco);
			return true;
		}else
			return false;
	}


}
