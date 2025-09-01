package com.mx.ApiRestComedor.Entity;


import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

/*CREATE TABLE MESEROS(
ID NUMBER PRIMARY KEY,
NOMBRE VARCHAR2(70) NOT NULL,
APP VARCHAR2(70) NOT NULL,
APM VARCHAR2(70),
SUELDO NUMBER NOT NULL
);*/

@Entity
@Table (name = "MESEROS")
@Data
public class Meseros {
	
	@Id
	@Column (name = "ID")
	private Integer id;
	
	@Column (name = "NOMBRE")
	private String nombre;
	
	@Column (name = "APP")
	private String app;
	
	@Column (name = "APM")
	private String apm;
	
	@Column (name = "SUELDO") 
	private Float sueldo;
	
	//cardinalidad un mesero tiene varias mesas
	@OneToMany(mappedBy = "mesero", cascade = CascadeType.ALL)
	@JsonIgnore
	private List<Mesas> listaMesas = new ArrayList<>();
	
	
	

}
