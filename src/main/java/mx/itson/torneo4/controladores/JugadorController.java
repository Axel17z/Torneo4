/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.itson.torneo4.controladores;

import java.util.ArrayList;
import mx.itson.torneo4.entidades.Jugador;
import mx.itson.torneo4.modelos.JugadorModel;

/**
 *
 * @author alumnog
 */
public class JugadorController {
    
    JugadorModel modelo = new JugadorModel();

    public boolean crear(Jugador jugador){
    
        return modelo.crear(jugador);
    }
    
    public boolean editar(Jugador jugador){
    
        return modelo.editar(jugador);
    }

    public boolean eliminar(Jugador jugador){
    
        return  modelo.eliminar(jugador);
    }
    
    public ArrayList<Jugador> listar(){
        ArrayList<Jugador> lista = modelo.listar();
        return lista;
    }

    public void ver(){}
    
}
