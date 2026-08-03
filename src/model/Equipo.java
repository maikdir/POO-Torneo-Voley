package model;

import Interface.EquipoI;

import java.util.ArrayList;
import java.util.List;

public class Equipo implements EquipoI {
    private String nombre;
    private Jugador jugador1;
    private Jugador jugador2;
    private Jugador suplente;

    public Equipo(String nombreEquipo, Jugador j1, Jugador j2, Jugador suplente) {
        this.nombre = nombreEquipo;
        this.jugador1 = j1;
        this.jugador2 = j2;
        this.suplente = suplente;
    }

    public String getNombre() {
        return nombre;
    }

    public Jugador getAnotador(){
        return Math.random() < 0.5 ? jugador1 : jugador2;
    }

    public void mostrarEstadisticas() {
        System.out.println(jugador1);
        System.out.println(jugador2);
        if (suplente!=null) {
            System.out.println(suplente);
        }
    }

    public List<Jugador> getJugadores() {
        List<Jugador> jugadores = new ArrayList<>();
        jugadores.add(jugador1);
        jugadores.add(jugador2);
        if (suplente != null) {
            jugadores.add(suplente);
        }
        return jugadores;
    }
}
