package edu.upc.dsa.models;

public class Vuelo {

    String idDron;
    String idPiloto;
    String dia;
    String hora;
    float duracion;
    float latIn;
    float lonIn;
    float latFin;
    float lonFin;
    Dron dron;
    Piloto piloto;

    public Vuelo(){}

    public Vuelo(String idDron, String idPiloto, String dia, String hora, float duracion, float latIn, float lonIn, float latFin, float lonFin) {
        this.idDron = idDron;
        this.idPiloto = idPiloto;
        this.dia = dia;
        this.hora = hora;
        this.duracion = duracion;
        this.latIn = latIn;
        this.lonIn = lonIn;
        this.latFin = latFin;
        this.lonFin = lonFin;
    }

    public Dron getDron(){
        return dron;
    }

    public Piloto getPiloto(){
        return piloto;
    }

    public String getIdDron() {
        return idDron;
    }

    public void setIdDron(String idDron) {
        this.idDron = idDron;
    }

    public String getIdPiloto() {
        return idPiloto;
    }

    public void setIdPiloto(String idPiloto) {
        this.idPiloto = idPiloto;
    }

    public String getDia() {
        return dia;
    }

    public void setDia(String dia) {
        this.dia = dia;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public float getDuración() {
        return duracion;
    }

    public void setDuracion(float duracion) {
        this.duracion = duracion;
    }

    public float getLatIn() {
        return latIn;
    }

    public void setLatIn(float latIn) {
        this.latIn = latIn;
    }

    public float getLonIn() {
        return lonIn;
    }

    public void setLonIn(float lonIn) {
        this.lonIn = lonIn;
    }

    public float getLatFin() {
        return latFin;
    }

    public void setLatFin(float latFin) {
        this.latFin = latFin;
    }

    public float getLonFin() {
        return lonFin;
    }

    public void setLonFin(float lonFin) {
        this.lonFin = lonFin;
    }
}
