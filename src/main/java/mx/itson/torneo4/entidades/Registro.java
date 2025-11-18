/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.itson.torneo4.entidades;

/**
 *
 * @author alumnog
 */
public class Registro {
    private int id;
    private Jugador jugador;
    private Torneo torneo;
    private Boolean estado;
    private double costo;

    public Registro() {}

    public Registro(Jugador jugador, Torneo torneo, Boolean estado, double costo) {
        this.jugador = jugador;
        this.torneo = torneo;
        this.estado = estado;
        this.costo = costo;
    }

    public Registro(int id, Jugador jugador, Torneo torneo, Boolean estado, double costo) {
        this.id = id;
        this.jugador = jugador;
        this.torneo = torneo;
        this.estado = estado;
        this.costo = costo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Jugador getJugador() {
        return jugador;
    }

    public void setJugador(Jugador jugador) {
        this.jugador = jugador;
    }

    public Torneo getTorneo() {
        return torneo;
    }

    public void setTorneo(Torneo torneo) {
        this.torneo = torneo;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }
    
    
}
