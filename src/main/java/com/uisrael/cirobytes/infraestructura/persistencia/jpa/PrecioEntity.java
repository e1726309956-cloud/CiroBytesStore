package com.uisrael.cirobytes.infraestructura.persistencia.jpa;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "precios")

public class PrecioEntity implements Serializable {
	

	private static final long serialVersionUID = 1L;
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPrecio;

    @ManyToOne
    @JoinColumn(name = "id_producto")
    private ProductoEntity producto;

    private Double precioCompra;
    private Double precioVenta;

    private java.util.Date fechaInicio;
    private java.util.Date fechaFin;

    private String activo;

}
