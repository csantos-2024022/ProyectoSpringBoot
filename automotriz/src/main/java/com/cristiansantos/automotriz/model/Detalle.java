package com.cristiansantos.automotriz.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "detalles")
public class Detalle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo_Detalles")
    private Integer codigoDetalles;

    @ManyToOne
    @JoinColumn(name = "producto", referencedColumnName = "codigo_Productos")
    private Producto producto;

    @Column(name = "cantidad")
    private Integer cantidad;

    @Column(name = "precio")
    private BigDecimal precio;

    public Detalle() {
    }

    public Detalle(Integer codigoDetalles, Producto producto, Integer cantidad, BigDecimal precio) {
        this.codigoDetalles = codigoDetalles;
        this.producto = producto;
        this.cantidad = cantidad;
        this.precio = precio;
    }

    public Integer getCodigoDetalles() {
        return codigoDetalles;
    }

    public void setCodigoDetalles(Integer codigoDetalles) {
        this.codigoDetalles = codigoDetalles;
    }



    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }
}
