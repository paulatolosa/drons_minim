package edu.upc.dsa.models;

public class Piloto {

    String id;
    String nombre;
    String apellidos;
    float horasVuelo;
    boolean disponible;

    public Piloto() { }

    public Piloto(String id, String nombre, String apellidos) {
        this.id = id;
        this.nombre = nombre;
        this.apellidos = apellidos;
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

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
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




}
