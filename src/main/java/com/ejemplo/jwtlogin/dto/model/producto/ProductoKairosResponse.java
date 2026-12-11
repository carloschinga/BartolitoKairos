package com.ejemplo.jwtlogin.dto.model.producto;

import java.io.Serializable;
import java.math.BigDecimal;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ProductoKairosResponse implements Serializable {
	/**
	* 
	*/
	private static final long serialVersionUID = -3067125396916294452L;

	private String kairosId; 
	private String productosId;
	private String descripcion;
	private String laboratoriosId;
	private String laboratorio;
	private String presentacionesId;
    private String presentacion;
	private String genericos;
    private Double precioPVF;
    private Double precioPPS;
	private String estado;
    private String bart_kairos_productos_id;

}
