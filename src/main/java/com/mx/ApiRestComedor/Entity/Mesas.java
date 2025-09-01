package com.mx.ApiRestComedor.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

/*CREATE TABLE MESAS(
ID NUMBER PRIMARY KEY,
NUM_MESA NUMBER NOT NULL,
NUM_SILLAS NUMBER NOT NULL,
ID_MESERO NUMBER NOT NULL,
FOREIGN KEY(ID_MESERO) REFERENCES MESERO(ID)
);*/

@Entity
@Table (name = "MESAS")
@Data
public class Mesas {
	
	@Id
	@Column (name = "ID")
	private Integer id;
	
	@Column (name = "NUM_MESA")
	private Integer numMesas;
	
	@Column (name = "NUM_SILLAS")
	private Integer numSillas;
	
	//cardinalidad muchas mesas pertencen a 1 mesero
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn (name = "ID_MESERO")
	private Meseros mesero;
	

}
