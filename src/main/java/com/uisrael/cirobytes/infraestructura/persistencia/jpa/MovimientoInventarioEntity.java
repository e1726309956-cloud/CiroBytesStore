package com.uisrael.cirobytes.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.Data;

@Data
@Entity
@Table(name = "movimientos_inventario")
public class MovimientoInventarioEntity implements Serializable {

	 private static final long serialVersionUID = 1L;

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "id_movimiento")
	    private Integer idMovimiento;

	    @ManyToOne
	    @JoinColumn(name = "id_producto")
	    private ProductoEntity producto;

	    @Column(name = "tipo_movimiento", length = 20)
	    private String tipoMovimiento;

	    private Integer cantidad;

	    @Temporal(TemporalType.TIMESTAMP)
	    @Column(name = "fecha_movimiento")
	    private Date fechaMovimiento;

	    @Column(length = 255)
	    private String observacion;
	    
}
