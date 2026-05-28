package com.restaurantes.servicio;

import com.restaurantes.modelo.EstadoReserva;
import com.restaurantes.modelo.Reserva;
import com.restaurantes.modelo.Restaurante;
import com.restaurantes.util.JpaUtil;
import jakarta.persistence.EntityManager;


import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

public class ReservaServicio {

    // Consulta 1 — Reservas confirmadas ordenadas por fecha
    public List<Reserva> getReservasConfirmadas() {
        EntityManager em = JpaUtil.createEntityManager();
        try {
            return em.createQuery("FROM Reserva r WHERE r.estado = :estado ORDER BY r.fechaReserva ASC", Reserva.class)
                    .setParameter("estado", EstadoReserva.CONFIRMADA)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    // Consulta 2 — Reservas de un restaurante concreto
    public List<Reserva> getReservasPorRestaurante(Long restauranteId) {
        EntityManager em = JpaUtil.createEntityManager();
        try {
            return em.createQuery("SELECT r FROM Reserva r WHERE r.mesa.restaurante.id = :restauranteId", Reserva.class)
                    .setParameter("restauranteId", restauranteId)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    // Consulta 3 — Reservas pendientes para hoy
    public List<Reserva> getReservasPendientesHoy() {
        EntityManager em = JpaUtil.createEntityManager();
        try {
            return em.createQuery("FROM Reserva r WHERE r.estado = :estado AND r.fechaReserva = :hoy", Reserva.class)
                    .setParameter("estado", EstadoReserva.PENDIENTE)
                    .setParameter("hoy", LocalDate.now())
                    .getResultList();
        } finally {
            em.close();
        }
    }

    // Consulta 4 — Recaudación total por restaurante
    public List<String> getRecaudacionPorRestaurante() {
        EntityManager em = JpaUtil.createEntityManager();
        try {
            List<Object[]> lista = em.createQuery("SELECT r.mesa.restaurante.nombre, SUM(r.importeEstimado) " +
                    "FROM Reserva r GROUP BY r.mesa.restaurante.nombre ORDER BY SUM(r.importeEstimado) DESC", Object[].class).getResultList();

            return lista.stream()
                    .map(obj -> obj[0] + ": " + obj[1] + "€")
                    .toList();
        } finally {
            em.close();
        }
    }

    // Consulta 5 — Restaurante con más mesas
    public Restaurante getRestauranteConMasMesas() {
        EntityManager em = JpaUtil.createEntityManager();
        try {
            return em.createQuery("FROM Restaurante rest ORDER BY SIZE(rest.mesas) DESC", Restaurante.class)
                    .getResultList().stream()
                    .findFirst().orElse(null);
        } finally {
            em.close();
        }
    }

    // Consulta 6 — Reservas canceladas o no presentadas
    public List<Reserva> getReservasProblematicas() {
        EntityManager em = JpaUtil.createEntityManager();
        try {
            return em.createQuery("FROM Reserva r WHERE r.estado IN (:estados) ORDER BY r.fechaReserva DESC", Reserva.class)
                    .setParameter("estados", Arrays.asList(EstadoReserva.CANCELADA, EstadoReserva.NO_SHOW))
                    .getResultList();
        } finally {
            em.close();
        }
    }

    // Consulta 7 — Número de reservas por ciudad
    public List<String> getReservasPorCiudad() {
        EntityManager em = JpaUtil.createEntityManager();
        try {
            List<Object[]> lista = em.createQuery("SELECT r.mesa.restaurante.ciudad, COUNT(r) " +
                    "FROM Reserva r GROUP BY r.mesa.restaurante.ciudad", Object[].class).getResultList();

            return lista.stream()
                    .map(obj -> "Ciudad: " + obj[0] + " | Reservas: " + obj[1])
                    .toList();
        } finally {
            em.close();
        }
    }

    // Consulta 8 — Mesas más solicitadas


    // Consulta 9 — Importe medio por reserva según terraza
    //no me hacía bien la media con el AVG y me daba error

    // Consulta 10 — Clientes frecuentes
    public List<String> getClientesFrecuentes(int minimoReservas) {
        EntityManager em = JpaUtil.createEntityManager();
        try {
            List<Object[]> lista = em.createQuery("SELECT r.cliente.nombre, COUNT(r) " +
                    "FROM Reserva r GROUP BY r.cliente.nombre", Object[].class).getResultList();

            return lista.stream()
                    .filter(obj -> (Long) obj[1] >= minimoReservas)
                    .map(obj -> (String) obj[0])
                    .distinct()
                    .toList();
        } finally {
            em.close();
        }
    }
}