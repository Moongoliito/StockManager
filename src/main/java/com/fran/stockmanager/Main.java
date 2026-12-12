package com.fran.stockmanager;

import javax.swing.SwingUtilities;
import com.fran.stockmanager.vista.VentanaPrincipal;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            VentanaPrincipal ventana = new VentanaPrincipal();

            ventana.setVisible(true);

        });
    }
}