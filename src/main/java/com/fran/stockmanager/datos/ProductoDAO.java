package com.fran.stockmanager.datos;

import com.fran.stockmanager.modelo.Producto;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;

public class ProductoDAO {

    private final String ARCHIVO = "productos.json";

    private final Gson gson =
            new GsonBuilder().setPrettyPrinting().create();

    private ArrayList<Producto> productos;

    public ProductoDAO() {
        productos = cargarProductos();
    }

    // Cargar productos desde JSON
    private ArrayList<Producto> cargarProductos() {

        File archivo = new File(ARCHIVO);

        if (!archivo.exists()) {
            return new ArrayList<>();
        }

        try (FileReader lector = new FileReader(archivo)) {

            Type tipo = new TypeToken<ArrayList<Producto>>() {
            }.getType();

            ArrayList<Producto> lista = gson.fromJson(lector, tipo);

            if (lista == null) {
                return new ArrayList<>();
            }

            return lista;

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Error al cargar los productos", e);
        }
    }

    // Guardar productos en JSON
    private void guardarProductos() {

        try (FileWriter escritor = new FileWriter(ARCHIVO)) {

            gson.toJson(productos, escritor);

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Error al guardar los productos", e);
        }
    }

    // CREATE: añadir producto
    public void agregarProducto(Producto producto) {

        producto.setId(generarId());

        productos.add(producto);

        guardarProductos();
    }

    // READ: obtener todos los productos
    public ArrayList<Producto> obtenerProductos() {

        return new ArrayList<>(productos);
    }

    // Buscar producto por ID
    public Producto buscarPorId(int id) {

        for (Producto producto : productos) {

            if (producto.getId() == id) {
                return producto;
            }
        }

        return null;
    }

    // UPDATE: modificar producto
    public boolean actualizarProducto(Producto producto) {

        for (int i = 0; i < productos.size(); i++) {

            if (productos.get(i).getId() == producto.getId()) {

                productos.set(i, producto);

                guardarProductos();

                return true;
            }
        }

        return false;
    }

    // DELETE: eliminar producto
    public boolean eliminarProducto(int id) {

        Producto producto = buscarPorId(id);

        if (producto != null) {

            productos.remove(producto);

            guardarProductos();

            return true;
        }

        return false;
    }

    // Generar ID automáticamente
    private int generarId() {

        int idMayor = 0;

        for (Producto producto : productos) {

            if (producto.getId() > idMayor) {
                idMayor = producto.getId();
            }
        }

        return idMayor + 1;
    }
}