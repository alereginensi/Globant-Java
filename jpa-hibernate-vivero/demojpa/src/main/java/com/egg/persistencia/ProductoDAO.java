package com.egg.persistencia;

import java.util.List;

import com.egg.entidades.Producto;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.RollbackException;

public class ProductoDAO {
    private final EntityManagerFactory emf = Persistence.createEntityManagerFactory("ViveroPU");
    private final EntityManager em = emf.createEntityManager();

    public void guardaProducto(Producto Producto) {
        em.getTransaction().begin();
        em.persist(Producto);
        em.getTransaction().commit();
    }

    public Producto buscarProducto(int id) {
        return em.find(Producto.class, id);
    }

    public void actualizarProducto(Producto Producto) throws RollbackException {
        try {
            em.getTransaction().begin();
            em.merge(Producto);
            em.getTransaction().commit();
        } catch (RollbackException e) {
            System.out.println("Error al realizar el commit de la transacción: " + e);
        } finally {
            System.out.println("Producto actualizada");
        }
    }

    public void eliminarProducto(Producto Producto) {
        em.getTransaction().begin();
        em.remove(Producto);
        em.getTransaction().commit();
    }

    public List<Producto> listarTodas() throws Exception {
        return em.createQuery("SELECT o FROM Producto o", Producto.class)
                .getResultList();
    }

    public void cerrarEntidades() throws Exception {
        try {
            if (em != null && em.isOpen()) {
                em.close();
            }
            if (emf != null && emf.isOpen()) {
                emf.close();
            }
        } catch (Exception e) {
            throw new Exception("Error al cerrar entidades");
        }
    }
}
