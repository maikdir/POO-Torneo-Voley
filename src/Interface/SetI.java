package Interface;

import model.Equipo;

public interface SetI {
    void registrarPunto(Equipo eq1, Equipo eq2);
    boolean setTerminado();
    int ObtenerGanadorSet();
    String mostrarMarcador();
}
