package view;

import javax.swing.*;
import java.awt.*;

public class VentanaPartido extends JFrame {
    private JLabel equipo1Label;
    private JLabel equipo2Label;
    private JLabel puntajeLabel;
    private JLabel estadoLabel;
    private boolean continuar = false;

    public VentanaPartido(String eq1, String eq2) {
        setTitle("Partido de Voley 2 vs 2");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        estadoLabel = new JLabel("Set 1", SwingConstants.CENTER);
        estadoLabel.setFont(new Font("Arial", Font.BOLD, 18));
        add(estadoLabel, BorderLayout.NORTH);

        JPanel panelCentro = new JPanel();
        panelCentro.setLayout(new GridLayout(3, 1, 10, 10));

        equipo1Label = new JLabel(eq1, SwingConstants.CENTER);
        equipo1Label.setFont(new Font("Arial", Font.PLAIN, 16));
        equipo2Label = new JLabel(eq2, SwingConstants.CENTER);
        equipo2Label.setFont(new Font("Arial", Font.PLAIN, 16));


        puntajeLabel = new JLabel("0 - 0", SwingConstants.CENTER);
        puntajeLabel.setFont(new Font("Arial", Font.BOLD, 40));

        panelCentro.add(equipo1Label);
        panelCentro.add(puntajeLabel);
        panelCentro.add(equipo2Label);

        add(panelCentro, BorderLayout.CENTER);

        JButton btnSiguiente = new JButton("Siguiente");
        btnSiguiente.setFocusPainted(false);

        btnSiguiente.addActionListener(e -> continuar = true);

        add(btnSiguiente, BorderLayout.SOUTH);

        ((JComponent) getContentPane()).setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setVisible(true);
    }

    public void actualizarPuntaje (int p1, int p2) {
        puntajeLabel.setText(p1 + " - " + p2);
        repaint();
    }

    public void actualizarEstado(String texto) {
        estadoLabel.setText(texto);
        repaint();
    }

    public void esperarSiguiente() {
        continuar = false;

        while (!continuar) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

}
