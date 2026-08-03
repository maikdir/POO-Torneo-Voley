package model;

import Interface.JugadorI;

public class Jugador implements JugadorI {

    private String nombre;
    private int numero;
    private int aces;
    private int bloqueos;
    private int ataques;

    public Jugador(String unNombre, int unNumero) {
        this.nombre = unNombre;
        this.numero = unNumero;
    }

    @Override
    public void sumarEstadisticaAleatoria() {
        int tipoJugada = (int)(Math.random()*3);
        switch(tipoJugada){
            case 0: this.aces++;
            case 1: this.bloqueos++;
            case 2: this.ataques++;
        }
    }

    @Override
    public String toString() {
        return nombre + " #" + numero + " | Aces: " + aces + ", Bloqueos: " + bloqueos + ", Ataques: " + ataques;
    }

    public String getNombre() {
        return nombre;
    }

    public int getAces() {
        return aces;
    }

    public int getBloqueos() {
        return bloqueos;
    }

    public int getAtaques() {
        return ataques;
    }
}
