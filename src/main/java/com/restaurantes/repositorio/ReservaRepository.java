package com.restaurantes.repositorio;

import com.restaurantes.modelo.Reserva;
import com.restaurantes.modelo.EstadoReserva;
import jakarta.persistence.EntityManager;
import com.restaurantes.util.JpaUtil;

import java.util.List;

public class ReservaRepository extends JpaRepository<Reserva, Long> {

    public ReservaRepository() {
        super(Reserva.class);
    }

    // CONSULTAS PERSONALIZADAS (JPQL)

    public List<Reserva> findByEstado(EstadoReserva estado) {
        EntityManager em = JpaUtil.createEntityManager();
        try {
            return em.createQuery("FROM Reserva r WHERE r.estado = :estado", Reserva.class)
                    .setParameter("estado", estado)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public List<Reserva> findByClienteId(Long clienteId) {
        EntityManager em = JpaUtil.createEntityManager();
        try {
            return em.createQuery("SELECT r FROM Reserva r JOIN r.cliente c WHERE c.id = :clienteId", Reserva.class)
                    .setParameter("clienteId", clienteId)
                    .getResultList();
        } finally {
            em.close();
        }
    }
}
