package com.fran.stockmanager.vista;

import javax.swing.*;
import java.awt.*;

import com.fran.stockmanager.modelo.Producto;

public class VentanaProducto extends JDialog {

    private JTextField txtNombre;
    private JComboBox<String> cmbCategoria;
    private JTextField txtCantidad;
    private JTextField txtPrecio;

    private Producto producto;

    public VentanaProducto(JFrame padre, Producto existente) {

        super(padre, true);

        setTitle(existente == null
                ? "Nuevo producto" : "Editar producto");

        setSize(450, 350);
        setResizable(false);
        setLocationRelativeTo(padre);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 15));

        panel.setBorder(
                BorderFactory.createEmptyBorder(25, 25, 25, 25));

        panel.setBackground(new Color(241, 245, 249));

        txtNombre = new JTextField();

        String[] categorias = {
                "Informatica",
                "Electronica",
                "Accesorios",
                "Oficina",
                "Otros"
        };

        cmbCategoria = new JComboBox<>(categorias);

        txtCantidad = new JTextField();
        txtPrecio = new JTextField();

        panel.add(new JLabel("Nombre:"));
        panel.add(txtNombre);

        panel.add(new JLabel("Categoria:"));
        panel.add(cmbCategoria);

        panel.add(new JLabel("Cantidad:"));
        panel.add(txtCantidad);

        panel.add(new JLabel("Precio unitario (€):"));
        panel.add(txtPrecio);

        JButton btnCancelar = new JButton("Cancelar");
        JButton btnGuardar = new JButton("Guardar");

        btnGuardar.setBackground(new Color(37, 99, 235));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setOpaque(true);
        btnGuardar.setBorderPainted(false);

        panel.add(btnCancelar);
        panel.add(btnGuardar);

        setContentPane(panel);

        // Cargar los datos si estamos editando
        if (existente != null) {

            txtNombre.setText(existente.getNombre());

            cmbCategoria.setSelectedItem(
                    existente.getCategoria());

            txtCantidad.setText(
                    String.valueOf(existente.getCantidad()));

            txtPrecio.setText(
                    String.valueOf(existente.getPrecio()));
        }

        btnCancelar.addActionListener(e -> dispose());

        btnGuardar.addActionListener(e -> guardar(existente));
    }

    private void guardar(Producto existente) {

        String nombre = txtNombre.getText().trim();

        String categoria =
                (String) cmbCategoria.getSelectedItem();

        if (nombre.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Introduce el nombre del producto");

            return;
        }

        try {

            int cantidad = Integer.parseInt(
                    txtCantidad.getText().trim());

            double precio = Double.parseDouble(
                    txtPrecio.getText().trim().replace(",", "."));

            if (cantidad < 0 || precio < 0
                    || !Double.isFinite(precio)) {

                JOptionPane.showMessageDialog(this,
                        "La cantidad y el precio deben ser validos y positivos o cero");

                return;
            }

            int id = 0;

            if (existente != null) {
                id = existente.getId();
            }

            producto = new Producto(
                    id, nombre, categoria, cantidad, precio);

            dispose();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                    "Introduce una cantidad y un precio validos");
        }
    }

    public Producto getProducto() {
        return producto;
    }
}