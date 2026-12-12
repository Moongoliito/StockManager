package com.fran.stockmanager.utilidades;

import com.fran.stockmanager.modelo.Producto;

import java.io.File;
import java.io.IOException;
import java.io.BufferedWriter;
import java.nio.file.Files;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Locale;

public class ExportadorCSV {

    public static void exportar(ArrayList<Producto> productos,
                               File archivo) throws IOException {

        try (BufferedWriter escritor = Files.newBufferedWriter(
                archivo.toPath(), StandardCharsets.UTF_8)) {

            // Permitir que Excel reconozca los caracteres UTF-8
            escritor.write('\uFEFF');

            // Cabecera del archivo
            escritor.write(
                    "ID;Nombre;Categoria;Cantidad;Precio;Valor total");

            escritor.newLine();

            // Escribir todos los productos
            for (Producto producto : productos) {

                escritor.write(

                        producto.getId() + ";" +

                        escapar(producto.getNombre()) + ";" +

                        escapar(producto.getCategoria()) + ";" +

                        producto.getCantidad() + ";" +

                        String.format(Locale.forLanguageTag("es-ES"),
                                "%.2f", producto.getPrecio()) + ";" +

                        String.format(Locale.forLanguageTag("es-ES"),
                                "%.2f", producto.calcularValorTotal())
                );

                escritor.newLine();
            }
        }
    }

    private static String escapar(String texto) {

        if (texto.matches("^[\\s]*[=+@\\-].*")) {
            texto = "'" + texto;
        }

        return "\"" + texto.replace("\"", "\"\"") + "\"";
    }
}