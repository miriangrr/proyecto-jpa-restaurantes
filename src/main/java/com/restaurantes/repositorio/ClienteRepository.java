package com.restaurantes.repositorio;

import com.restaurantes.modelo.Cliente;
import jakarta.persistence.EntityManager;
import com.restaurantes.util.JpaUtil;

import java.util.List;

public class ClienteRepository extends JpaRepository<Cliente, Long> {

    public ClienteRepository() {
        super(Cliente.class);
    }

    // CONSULTAS PERSONALIZADAS (JPQL)

    public List<Cliente> findClientesVip() {
        EntityManager em = JpaUtil.createEntityManager();
        try {
            return em.createQuery("FROM Cliente c WHERE c.vip = true", Cliente.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }
}