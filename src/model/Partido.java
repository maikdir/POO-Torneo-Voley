package model;

import Interface.PartidoI;
import view.VentanaPartido;

import java.util.ArrayList;
import java.util.List;

public class Partido implements PartidoI {

    private Equipo equipo1;
    private Equipo equipo2;
    private List<Set> sets = new ArrayList<>();
    private int setGanados1 = 0;
    private int setGanados2 = 0;
    private String estado = "En curso";
    private String ronda;

    public Partido(Equipo equipo1, Equipo equipo2, String ronda) {
        this.equipo1 = equipo1;
        this.equipo2 = equipo2;
        this.ronda = ronda;
    }

    @Override
    public Equipo jugarPartido() {
        int numeroSet = 1;

        VentanaPartido ventana = new VentanaPartido(
                equipo1.getNombre(),
                equipo2.getNombre()
        );

        ventana.actualizarEstado(
                "<html><b>" + ronda + "</b><br>" +
                        equipo1.getNombre() + " vs " + equipo2.getNombre() +
                        "</html>"
        );

        pausa(2000);

        while (setGanados1 < 2 && setGanados2 < 2) {

            ventana.actualizarPuntaje(0, 0);

            boolean esDesempate = setGanados1 == 1 && setGanados2 == 1;
            Set set = new Set(esDesempate);

            while (!set.setTerminado()) {

                set.registrarPunto(equipo1, equipo2);

                ventana.actualizarPuntaje(
                        set.getPuntosEquipo1(),
                        set.getPuntosEquipo2()
                );

                ventana.actualizarEstado(
                        "<html><b>" + ronda + "</b><br>" +
                                "Set " + numeroSet + "<br>" +
                                equipo1.getNombre() + " vs " + equipo2.getNombre() + "<br>" +
                                set.getPuntosEquipo1() + " - " + set.getPuntosEquipo2() +
                                "</html>"
                );

                pausa(200);
            }

            ventana.actualizarEstado(
                    "Set " + numeroSet + " finalizado: " + set.mostrarMarcador()
            );

            ventana.esperarSiguiente();

            int ganador = set.ObtenerGanadorSet();
            if (ganador == 1) setGanados1++;
            else setGanados2++;

            System.out.println("Set " + numeroSet + ": " + set.mostrarMarcador());
            sets.add(set);

            numeroSet++;
        }

        estado = "Finalizado";

        Equipo ganadorPartido = (setGanados1 > setGanados2) ? equipo1 : equipo2;

        System.out.println("Ganador del partido: " + ganadorPartido.getNombre());

        StringBuilder resumen = new StringBuilder("<html>");
        resumen.append("<b>").append(ronda).append("</b><br><br>");

        int i = 1;
        for (Set s : sets) {
            resumen.append("Set ").append(i++)
                    .append(": ").append(s.mostrarMarcador())
                    .append("<br>");
        }

        resumen.append("<br><b> GANADOR: ")
                .append(ganadorPartido.getNombre())
                .append("</b><br><br>");

        resumen.append("Estadísticas:<br>");

        for (Jugador j : ganadorPartido.getJugadores()) {
            resumen.append(j.getNombre())
                    .append(" | Aces: ").append(j.getAces())
                    .append(", Bloq: ").append(j.getBloqueos())
                    .append(", Ataq: ").append(j.getAtaques())
                    .append("<br>");
        }

        resumen.append("</html>");

        ventana.actualizarEstado(resumen.toString());

        ventana.esperarSiguiente();

        return ganadorPartido;
    }

    private void pausa(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Override
    public String mostrarEstado() {
        return estado;
    }
}