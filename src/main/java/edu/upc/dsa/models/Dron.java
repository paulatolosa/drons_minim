package edu.upc.dsa.models;

import edu.upc.dsa.util.RandomUtils;

public class Dron {

    String id;
    String nombre;
    String fabricante;
    String modelo;
    float horasVuelo;
    boolean disponible;
    boolean almacen;

    public Dron(){}

    public Dron(String id, String nombre, String fabricante, String modelo) {
        this.id = id;
        this.nombre = nombre;
        this.fabricante = fabricante;
        this.modelo = modelo;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public float getHorasVuelo() {
        return horasVuelo;
    }

    public void setHorasVuelo(float horasVuelo) {
        this.horasVuelo = horasVuelo;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public boolean isAlmacen() {
        return almacen;
    }

    public void setAlmacen(boolean almacen) {
        this.almacen = almacen;
    }

}