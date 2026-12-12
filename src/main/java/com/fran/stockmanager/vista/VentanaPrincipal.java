package com.fran.stockmanager.vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.filechooser.FileNameExtensionFilter;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Locale;
import java.io.File;
import java.io.IOException;

import com.fran.stockmanager.modelo.Producto;
import com.fran.stockmanager.datos.ProductoDAO;
import com.fran.stockmanager.utilidades.ExportadorCSV;

public class VentanaPrincipal extends JFrame {

    private JTable tabla;
    private DefaultTableModel modeloTabla;

    private JTextField txtBuscar;

    private JButton btnNuevo;
    private JButton btnEditar;
    private JButton btnEliminar;
    private JButton btnExportar;

    private JLabel lblProductos;
    private JLabel lblUnidades;
    private JLabel lblStockBajo;
    private JLabel lblValorTotal;

    private ProductoDAO dao;

    private final Color AZUL = new Color(37, 99, 235);
    private final Color FONDO = new Color(241, 245, 249);
    private final Color OSCURO = new Color(23, 35, 55);
    private final Color ROJO = new Color(220, 38, 38);
    private final Color VERDE = new Color(5, 150, 105);

    public VentanaPrincipal() {

        dao = new ProductoDAO();

        setTitle("StockManager - Gestión de inventario");
        setSize(1100, 650);
        setMinimumSize(new Dimension(900, 550));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        crearInterfaz();
        configurarEventos();
        cargarTabla();
    }

    private void crearInterfaz() {

        JPanel principal = new JPanel(new BorderLayout(15, 15));

        principal.setBackground(FONDO);
        principal.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20));

        setContentPane(principal);

        // Cabecera
        JPanel superior = new JPanel(new BorderLayout(10, 15));
        superior.setOpaque(false);

        JLabel titulo = new JLabel("StockManager");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 30));
        titulo.setForeground(OSCURO);

        JLabel subtitulo = new JLabel("Gestión de inventario");
        subtitulo.setFont(new Font("SansSerif", Font.PLAIN, 15));

        JPanel cabecera = new JPanel(new GridLayout(2, 1));
        cabecera.setOpaque(false);

        cabecera.add(titulo);
        cabecera.add(subtitulo);

        superior.add(cabecera, BorderLayout.NORTH);

        // Estadísticas
        JPanel estadisticas = new JPanel(new GridLayout(1, 4, 15, 0));
        estadisticas.setOpaque(false);

        lblProductos = new JLabel("0");
        lblUnidades = new JLabel("0");
        lblStockBajo = new JLabel("0");
        lblValorTotal = new JLabel("0,00 €");

        estadisticas.add(crearTarjeta(
                "Productos", lblProductos, AZUL));

        estadisticas.add(crearTarjeta(
                "Unidades", lblUnidades, VERDE));

        estadisticas.add(crearTarjeta(
                "Stock bajo", lblStockBajo, ROJO));

        estadisticas.add(crearTarjeta(
                "Valor inventario", lblValorTotal, OSCURO));

        superior.add(estadisticas, BorderLayout.CENTER);

        // Buscador
        JPanel herramientas = new JPanel(new BorderLayout(10, 0));
        herramientas.setOpaque(false);

        txtBuscar = new JTextField();
        txtBuscar.setFont(new Font("SansSerif", Font.PLAIN, 14));
        txtBuscar.setPreferredSize(new Dimension(250, 40));

        JPanel buscador = new JPanel(new BorderLayout(10, 0));
        buscador.setOpaque(false);

        buscador.add(new JLabel("Buscar producto:"), BorderLayout.WEST);
        buscador.add(txtBuscar, BorderLayout.CENTER);

        btnNuevo = crearBoton("+ Nuevo producto", AZUL);

        herramientas.add(buscador, BorderLayout.CENTER);
        herramientas.add(btnNuevo, BorderLayout.EAST);

        superior.add(herramientas, BorderLayout.SOUTH);

        principal.add(superior, BorderLayout.NORTH);

        // Tabla
        String[] columnas = {
                "ID", "Nombre", "Categoría",
                "Cantidad", "Precio", "Valor total"
        };

        modeloTabla = new DefaultTableModel(columnas, 0) {

            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tabla = new JTable(modeloTabla);

        tabla.setRowHeight(35);
        tabla.setFont(new Font("SansSerif", Font.PLAIN, 14));
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setSelectionBackground(new Color(219, 234, 254));
        tabla.setSelectionForeground(OSCURO);
        tabla.setShowVerticalLines(false);
        tabla.setFillsViewportHeight(true);

        tabla.getTableHeader().setFont(
                new Font("SansSerif", Font.BOLD, 14));

        tabla.getTableHeader().setPreferredSize(
                new Dimension(0, 40));

        tabla.getTableHeader().setReorderingAllowed(false);

        configurarColoresTabla();

        JScrollPane scroll = new JScrollPane(tabla);

        principal.add(scroll, BorderLayout.CENTER);

        // Botones inferiores
        JPanel botones = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 10, 0));

        botones.setOpaque(false);

        btnEditar = crearBoton("Editar producto", AZUL);
        btnEliminar = crearBoton("Eliminar producto", ROJO);
        btnExportar = crearBoton("Exportar CSV", VERDE);

        botones.add(btnEditar);
        botones.add(btnEliminar);
        botones.add(btnExportar);

        principal.add(botones, BorderLayout.SOUTH);
    }

    // Resaltar productos con poco stock
    private void configurarColoresTabla() {

        tabla.setDefaultRenderer(Object.class,
                new DefaultTableCellRenderer() {

            @Override
            public Component getTableCellRendererComponent(
                    JTable tabla, Object valor,
                    boolean seleccionado, boolean foco,
                    int fila, int columna) {

                Component componente =
                        super.getTableCellRendererComponent(
                                tabla, valor, seleccionado,
                                foco, fila, columna);

                int filaModelo =
                        tabla.convertRowIndexToModel(fila);

                int cantidad = (int) modeloTabla.getValueAt(
                        filaModelo, 3);

                if (seleccionado) {

                    componente.setBackground(
                            new Color(219, 234, 254));

                    componente.setForeground(OSCURO);

                } else if (cantidad < 5) {

                    componente.setBackground(
                            new Color(254, 226, 226));

                    componente.setForeground(
                            new Color(185, 28, 28));

                } else {

                    componente.setBackground(Color.WHITE);
                    componente.setForeground(OSCURO);
                }

                return componente;
            }
        });
    }

    // Eventos
    private void configurarEventos() {

        btnNuevo.addActionListener(e -> agregarProducto());

        btnEditar.addActionListener(e -> editarProducto());

        btnEliminar.addActionListener(e -> eliminarProducto());

        btnExportar.addActionListener(e -> exportarCSV());

        // Editar mediante doble clic
        tabla.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                if (e.getClickCount() == 2
                        && tabla.rowAtPoint(e.getPoint()) != -1) {

                    editarProducto();
                }
            }
        });

        // Buscar mientras escribimos
        txtBuscar.getDocument().addDocumentListener(
                new DocumentListener() {

            @Override
            public void insertUpdate(DocumentEvent e) {
                cargarTabla();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                cargarTabla();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                cargarTabla();
            }
        });
    }

    // CREATE
    private void agregarProducto() {

        VentanaProducto ventana =
                new VentanaProducto(this, null);

        ventana.setVisible(true);

        Producto producto = ventana.getProducto();

        if (producto != null) {

            try {

                dao.agregarProducto(producto);

                cargarTabla();

                JOptionPane.showMessageDialog(this,
                        "Producto añadido correctamente");

            } catch (IllegalStateException e) {
                mostrarError(e.getMessage());
            }
        }
    }

    // Obtener producto seleccionado
    private Producto obtenerSeleccionado() {

        int fila = tabla.getSelectedRow();

        if (fila == -1) {

            JOptionPane.showMessageDialog(this,
                    "Selecciona un producto de la tabla");

            return null;
        }

        int filaModelo = tabla.convertRowIndexToModel(fila);

        int id = (int) modeloTabla.getValueAt(filaModelo, 0);

        return dao.buscarPorId(id);
    }

    // UPDATE
    private void editarProducto() {

        Producto seleccionado = obtenerSeleccionado();

        if (seleccionado == null) {
            return;
        }

        VentanaProducto ventana =
                new VentanaProducto(this, seleccionado);

        ventana.setVisible(true);

        Producto modificado = ventana.getProducto();

        if (modificado != null) {

            try {

                if (dao.actualizarProducto(modificado)) {

                    cargarTabla();

                    JOptionPane.showMessageDialog(this,
                            "Producto actualizado correctamente");
                }

            } catch (IllegalStateException e) {
                mostrarError(e.getMessage());
            }
        }
    }

    // DELETE
    private void eliminarProducto() {

        Producto seleccionado = obtenerSeleccionado();

        if (seleccionado == null) {
            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(
                this,
                "¿Quieres eliminar " + seleccionado.getNombre() + "?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (respuesta == JOptionPane.YES_OPTION) {

            try {

                if (dao.eliminarProducto(seleccionado.getId())) {

                    cargarTabla();

                    JOptionPane.showMessageDialog(this,
                            "Producto eliminado correctamente");
                }

            } catch (IllegalStateException e) {
                mostrarError(e.getMessage());
            }
        }
    }

    // READ
    private void cargarTabla() {

        modeloTabla.setRowCount(0);

        String busqueda = txtBuscar.getText()
                .trim().toLowerCase(Locale.ROOT);

        ArrayList<Producto> productos = dao.obtenerProductos();

        for (Producto producto : productos) {

            String nombre = producto.getNombre()
                    .toLowerCase(Locale.ROOT);

            String categoria = producto.getCategoria()
                    .toLowerCase(Locale.ROOT);

            if (nombre.contains(busqueda)
                    || categoria.contains(busqueda)) {

                modeloTabla.addRow(new Object[] {

                        producto.getId(),
                        producto.getNombre(),
                        producto.getCategoria(),
                        producto.getCantidad(),
                        formatearPrecio(producto.getPrecio()),
                        formatearPrecio(
                                producto.calcularValorTotal())
                });
            }
        }

        actualizarEstadisticas();
    }

    // Estadísticas
    private void actualizarEstadisticas() {

        ArrayList<Producto> productos = dao.obtenerProductos();

        long unidades = 0;
        int stockBajo = 0;
        double valorTotal = 0;

        for (Producto producto : productos) {

            unidades += producto.getCantidad();

            valorTotal += producto.calcularValorTotal();

            if (producto.tieneStockBajo()) {
                stockBajo++;
            }
        }

        lblProductos.setText(String.valueOf(productos.size()));
        lblUnidades.setText(String.valueOf(unidades));
        lblStockBajo.setText(String.valueOf(stockBajo));
        lblValorTotal.setText(formatearPrecio(valorTotal));
    }

    // Exportar inventario a CSV
    private void exportarCSV() {

        ArrayList<Producto> productos = dao.obtenerProductos();

        if (productos.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "No hay productos para exportar");

            return;
        }

        JFileChooser selector = new JFileChooser();

        selector.setDialogTitle("Guardar inventario CSV");

        selector.setSelectedFile(new File("inventario.csv"));

        selector.setFileFilter(
                new FileNameExtensionFilter(
                        "Archivos CSV (*.csv)", "csv"));

        selector.setAcceptAllFileFilterUsed(false);

        int resultado = selector.showSaveDialog(this);

        if (resultado == JFileChooser.APPROVE_OPTION) {

            File archivo = selector.getSelectedFile();

            if (!archivo.getName()
                    .toLowerCase(Locale.ROOT).endsWith(".csv")) {

                archivo = new File(archivo.getAbsolutePath() + ".csv");
            }

            if (archivo.exists()) {

                int respuesta = JOptionPane.showConfirmDialog(
                        this,
                        "El archivo ya existe. ¿Quieres sobrescribirlo?",
                        "Confirmar",
                        JOptionPane.YES_NO_OPTION);

                if (respuesta != JOptionPane.YES_OPTION) {
                    return;
                }
            }

            try {

                ExportadorCSV.exportar(productos, archivo);

                JOptionPane.showMessageDialog(this,
                        "Inventario exportado correctamente");

            } catch (IOException e) {

                mostrarError("No se pudo exportar el archivo CSV");
            }
        }
    }

    // Formato de precios
    private String formatearPrecio(double precio) {

        return String.format(
                Locale.forLanguageTag("es-ES"),
                "%,.2f €", precio);
    }

    // Mostrar errores
    private void mostrarError(String mensaje) {

        JOptionPane.showMessageDialog(
                this,
                mensaje,
                "Error",
                JOptionPane.ERROR_MESSAGE);
    }

    // Crear tarjetas
    private JPanel crearTarjeta(String titulo, JLabel valor, Color color) {

        JPanel tarjeta = new JPanel(new GridLayout(2, 1, 0, 5));

        tarjeta.setBackground(Color.WHITE);

        tarjeta.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel etiqueta = new JLabel(titulo);

        etiqueta.setFont(new Font("SansSerif", Font.PLAIN, 14));

        valor.setFont(new Font("SansSerif", Font.BOLD, 25));
        valor.setForeground(color);

        tarjeta.add(etiqueta);
        tarjeta.add(valor);

        return tarjeta;
    }

    // Crear botones
    private JButton crearBoton(String texto, Color color) {

        JButton boton = new JButton(texto);

        boton.setBackground(color);
        boton.setForeground(Color.WHITE);
        boton.setFont(new Font("SansSerif", Font.BOLD, 13));
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setOpaque(true);

        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        boton.setBorder(
                BorderFactory.createEmptyBorder(12, 20, 12, 20));

        return boton;
    }
}