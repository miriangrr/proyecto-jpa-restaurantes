package com.restaurantes.repositorio;

import com.restaurantes.modelo.Restaurante;

public class RestauranteRepository extends JpaRepository<Restaurante, Long> {

    public RestauranteRepository() {
        super(Restaurante.class);
    }
}
