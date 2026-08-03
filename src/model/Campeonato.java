package model;

import java.util.ArrayList;
import java.util.List;
import Interface.CampeonatoI;

public class Campeonato implements CampeonatoI {
    private List<Equipo> equipos;

    public Campeonato(){
        equipos = new ArrayList<>();
        crearEquipos();
    }

    @Override
    public void crearEquipos() {
        for (int i =1; i<= 8; i++){
            String nombre = "Equipo " + i;
            Jugador jugador1 = new Jugador("TitularA" + i ,  1);
            Jugador jugador2 = new Jugador("TitularB" + i , 2);
            Jugador suplente = new Jugador("Suplente" + i, 3);
            equipos.add(new Equipo(nombre, jugador1,jugador2,suplente));
        }
    }

    @Override
    public void jugarTorneo() {
        System.out.println(" TORNEO DE VOLEY 2 vs 2");
        int ronda = 1;

        while (equipos.size() > 1){

            String rondaActual = nombreRonda(equipos.size());

            System.out.println("\n RONDA " + ronda + ": " + rondaActual);

            List<Equipo> ganadores = new ArrayList<>();

            for (int i = 0 ; i < equipos.size(); i += 2){
                Equipo equipo1 = equipos.get(i);
                Equipo equipo2 = equipos.get(i+1);

                System.out.println("\n==============================");
                System.out.println("Siguiente partido:");
                System.out.println(equipo1.getNombre() + " vs " + equipo2.getNombre());
                System.out.println("==============================\n");

                try {
                    Thread.sleep(1500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                Partido partido = new Partido(equipo1, equipo2, rondaActual);
                Equipo ganador = partido.jugarPartido();

                System.out.println("Estadísticas del equipo ganador: " + ganador.getNombre());
                ganador.mostrarEstadisticas();

                ganadores.add(ganador);

                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

            equipos = ganadores;
            ronda++;
        }

        Equipo campeon = equipos.get(0);

        System.out.println("\n CAMPEON DEL TORNEO: " + campeon.getNombre() +" !!");
        System.out.println("\n Estadísticas del campeon: ");
        campeon.mostrarEstadisticas();
    }

    @Override
    public String nombreRonda(int cantidadEquipos) {
        switch (cantidadEquipos){
            case 8:
                return "CUARTOS DE FINAL";
            case 4:
                return "SEMIFINALES";
            case 2:
                return "FINALES";
            default:
                return "ELIMINATORIA";
        }
    }
}