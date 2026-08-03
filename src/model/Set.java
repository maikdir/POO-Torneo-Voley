package model;

import Interface.SetI;

public class Set implements SetI {
    private int puntosEquipo1 = 0;
    private int puntosEquipo2 = 0;
    private int puntosNecesarios;

    public Set(boolean esDesempate){
       this.puntosNecesarios = esDesempate ? 15 : 21;
    }

    @Override
    public void registrarPunto(Equipo equipo1, Equipo equipo2) {
        boolean puntosEquipo1= Math.random() < 0.5;
        if(puntosEquipo1){
            this.puntosEquipo1++;
            equipo1.getAnotador().sumarEstadisticaAleatoria();
        }else{
            this.puntosEquipo2++;
            equipo2.getAnotador().sumarEstadisticaAleatoria();
        }
    }

    @Override
    public boolean setTerminado() {
        boolean puntosMinimos = puntosEquipo1 > puntosNecesarios  || puntosEquipo2 > puntosNecesarios;
        int diferenciaPuntos = Math.abs(puntosEquipo1 - puntosEquipo2);
        return puntosMinimos && diferenciaPuntos >= 2;
    }

    @Override
    public int ObtenerGanadorSet() {
        return puntosEquipo1 > puntosEquipo2 ? 1 : 2;
    }

    @Override
    public String mostrarMarcador() {
        return puntosEquipo1 + " - " + puntosEquipo2;
    }

    public int getPuntosEquipo1() {
        return puntosEquipo1;
    }

    public int getPuntosEquipo2() {
        return puntosEquipo2;
    }
}
