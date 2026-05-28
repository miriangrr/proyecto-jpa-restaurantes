package com.restaurantes.repositorio;

import com.restaurantes.modelo.Mesa;
import jakarta.persistence.EntityManager;
import com.restaurantes.util.JpaUtil;

import java.util.List;

public class MesaRepository extends JpaRepository<Mesa, Long> {

    public MesaRepository() {
        super(Mesa.class);
    }

    // CONSULTAS PERSONALIZADAS (JPQL)

    public List<Mesa> findMesasByRestauranteId(Long restauranteId) {
        EntityManager em = JpaUtil.createEntityManager();
        try {
            return em.createQuery("SELECT m FROM Mesa m JOIN m.restaurante r WHERE r.id = :restauranteId", Mesa.class)
                    .setParameter("restauranteId", restauranteId)
                    .getResultList();
        } finally {
            em.close();
        }
    }
}