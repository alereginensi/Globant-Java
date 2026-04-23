package com.egg.servicios;

import java.util.List;

import com.egg.entidades.Producto;
import com.egg.persistencia.ProductoDAO;

// Implementa interfaz AutoCloseable
public class ProductoServicio implements AutoCloseable {
    // Instancio a la unidad d persistencia para acceder a los metodos del EM
    private final ProductoDAO ProductoDAO;

    public ProductoServicio() {
        this.ProductoDAO = new ProductoDAO();
    }

    public void actualizarProducto(Producto Producto) {
        ProductoDAO.actualizarProducto(Producto);
    }

    public Producto encontrarProducto(int id) {
        return ProductoDAO.buscarProducto(id);
    }

    public void eliminarProducto(int id) {
        Producto Producto = ProductoDAO.buscarProducto(id);
        if (Producto != null) {
            ProductoDAO.eliminarProducto(Producto);
        } else {
            System.out.println("Producto con ID especificado no existe.");
        }
    }

    public void listarProductos() throws Exception {
        List<Producto> todasProductos = ProductoDAO.listarTodas();
        imprimirLista(todasProductos);
    }

    public void imprimirLista(List<Producto> listaRecibida) throws Exception {
        for (Producto unitariaProducto : listaRecibida) {
            System.out.println(unitariaProducto.getCodigoProducto() + " - " + unitariaProducto.getProveedor() + " - "
                    + unitariaProducto.getNombre());
        }
    }

    @Override
    public void close() throws Exception {
        ProductoDAO.cerrarEntidades();
    }
}
