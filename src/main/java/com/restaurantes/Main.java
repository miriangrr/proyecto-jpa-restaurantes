package com.restaurantes;

import com.restaurantes.modelo.*;
import com.restaurantes.servicio.ReservaServicio;
import com.restaurantes.repositorio.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        System.out.println("Arrancando app Sistema de Gestión de Reservas de Restaurantes");

        RestauranteRepository restauranteRepo = new RestauranteRepository();
        MesaRepository mesaRepo = new MesaRepository();
        ClienteRepository clienteRepo = new ClienteRepository();
        ReservaRepository reservaRepo = new ReservaRepository();
        ReservaServicio servicio = new ReservaServicio();

       /* // 1. RESTAURANTES
       Restaurante rest1 = new Restaurante(null, "The Roost Café", "Animal Crossing Town", "Calle de la Alpaca 1", "963000111", new ArrayList<>());
        Restaurante rest2 = new Restaurante(null, "Punch-Out Grill", "Mushroom Kingdom", "Avenida Champiñón 64", "914000222", new ArrayList<>());
        restauranteRepo.save(rest1);
        restauranteRepo.save(rest2);

        // 2. MESAS
        Mesa m1 = new Mesa(null, 1, 4, true, rest1, new ArrayList<>());
        Mesa m2 = new Mesa(null, 2, 2, false, rest1, new ArrayList<>());
        Mesa m3 = new Mesa(null, 3, 4, true, rest1, new ArrayList<>());
        Mesa m4 = new Mesa(null, 4, 6, false, rest1, new ArrayList<>());
        Mesa m5 = new Mesa(null, 5, 2, true, rest1, new ArrayList<>());
        Mesa m6 = new Mesa(null, 6, 4, false, rest1, new ArrayList<>());

        Mesa m7 = new Mesa(null, 7, 4, false, rest2, new ArrayList<>());
        Mesa m8 = new Mesa(null, 8, 2, false, rest2, new ArrayList<>());
        Mesa m9 = new Mesa(null, 9, 6, true, rest2, new ArrayList<>());
        Mesa m10 = new Mesa(null, 10, 4, false, rest2, new ArrayList<>());
        Mesa m11 = new Mesa(null, 11, 2, true, rest2, new ArrayList<>());
        Mesa m12 = new Mesa(null, 12, 4, false, rest2, new ArrayList<>());

        mesaRepo.save(m1); mesaRepo.save(m2); mesaRepo.save(m3); mesaRepo.save(m4); mesaRepo.save(m5); mesaRepo.save(m6);
        mesaRepo.save(m7); mesaRepo.save(m8); mesaRepo.save(m9); mesaRepo.save(m10); mesaRepo.save(m11); mesaRepo.save(m12);

        // 3. CLIENTES
        Cliente c1 = new Cliente(null, "Zelda Hyrule", "triforce@email.com", "600111002", false, new ArrayList<>());
        Cliente c2 = new Cliente(null, "Link Hero", "mastersword@email.com", "600111004", false, new ArrayList<>());
        Cliente c3 = new Cliente(null, "Samus Aran", "metroid@email.com", "600111006", true, new ArrayList<>());
        Cliente c4 = new Cliente(null, "Tom Nook", "bells@email.com", "600111007", false, new ArrayList<>());
        Cliente c5 = new Cliente(null, "Fox McCloud", "starfox@email.com", "600111008", false, new ArrayList<>());
        Cliente c6 = new Cliente(null, "Princess Peach", "toadstool@email.com", "600111009", true, new ArrayList<>());
        Cliente c7 = new Cliente(null, "Donkey Kong", "bananas@email.com", "600111010", false, new ArrayList<>());
        Cliente c8 = new Cliente(null, "Captain Falcon", "fzero@email.com", "600111011", true, new ArrayList<>());
        Cliente c9 = new Cliente(null, "Kirby Dreamland", "starrod@email.com", "600111012", true, new ArrayList<>());
        Cliente c10 = new Cliente(null, "Luigi Mario", "greenfire@email.com", "600111013", false, new ArrayList<>());

        clienteRepo.save(c1); clienteRepo.save(c2); clienteRepo.save(c3); clienteRepo.save(c4); clienteRepo.save(c5);
        clienteRepo.save(c6); clienteRepo.save(c7); clienteRepo.save(c8); clienteRepo.save(c9); clienteRepo.save(c10);

        LocalDate hoy = LocalDate.now();

        // 4. RESERVAS
        reservaRepo.save(new Reserva(null, hoy, LocalTime.of(14, 0), 4, EstadoReserva.CONFIRMADA, 86.50, m1, c1));
        reservaRepo.save(new Reserva(null, hoy, LocalTime.of(21, 30), 2, EstadoReserva.PENDIENTE, 42.00, m2, c2));
        reservaRepo.save(new Reserva(null, hoy, LocalTime.of(13, 30), 4, EstadoReserva.PENDIENTE, 95.00, m3, c3));
        reservaRepo.save(new Reserva(null, hoy, LocalTime.of(22, 0), 6, EstadoReserva.CONFIRMADA, 150.00, m4, c4));
        reservaRepo.save(new Reserva(null, hoy, LocalTime.of(14, 30), 2, EstadoReserva.PENDIENTE, 35.50, m5, c5));

        reservaRepo.save(new Reserva(null, hoy.plusDays(1), LocalTime.of(14, 0), 4, EstadoReserva.CONFIRMADA, 80.00, m6, c6));
        reservaRepo.save(new Reserva(null, hoy.plusDays(1), LocalTime.of(21, 0), 4, EstadoReserva.CONFIRMADA, 110.00, m7, c7));
        reservaRepo.save(new Reserva(null, hoy.plusDays(1), LocalTime.of(13, 0), 2, EstadoReserva.CANCELADA, 45.00, m8, c8));
        reservaRepo.save(new Reserva(null, hoy.plusDays(2), LocalTime.of(21, 30), 6, EstadoReserva.CONFIRMADA, 180.00, m9, c9));
        reservaRepo.save(new Reserva(null, hoy.plusDays(2), LocalTime.of(14, 0), 4, EstadoReserva.NO_SHOW, 75.00, m10, c10));

        reservaRepo.save(new Reserva(null, hoy.minusDays(1), LocalTime.of(15, 0), 2, EstadoReserva.COMPLETADA, 40.00, m11, c1));
        reservaRepo.save(new Reserva(null, hoy.minusDays(1), LocalTime.of(21, 0), 4, EstadoReserva.COMPLETADA, 90.00, m12, c2));
        reservaRepo.save(new Reserva(null, hoy.minusDays(1), LocalTime.of(13, 30), 4, EstadoReserva.CANCELADA, 85.00, m1, c3));
        reservaRepo.save(new Reserva(null, hoy.minusDays(2), LocalTime.of(22, 0), 2, EstadoReserva.COMPLETADA, 55.00, m2, c4));
        reservaRepo.save(new Reserva(null, hoy.minusDays(2), LocalTime.of(14, 30), 4, EstadoReserva.COMPLETADA, 120.00, m3, c5)); */

        // CONSULTAS

        System.out.println(" Consulta 1: Reservas confirmadas");
        servicio.getReservasConfirmadas().forEach(System.out::println);

        System.out.println("Consulta 2: Reservas de un restaurante concreto (ID: 1) ");
        servicio.getReservasPorRestaurante(1L).forEach(System.out::println);

        System.out.println("Consulta 3: Reservas pendientes para hoy");
        servicio.getReservasPendientesHoy().forEach(System.out::println);


        System.out.println("Consulta 4: Recaudación total por restaurante");
        servicio.getRecaudacionPorRestaurante().forEach(System.out::println);

        System.out.println(" Consulta 5: Restaurante con más mesas");
        System.out.println(servicio.getRestauranteConMasMesas());

        System.out.println("Consulta 6: Reservas canceladas o no presentadas");
        servicio.getReservasProblematicas().forEach(System.out::println);

        System.out.println(" Consulta 7: Número de reservas por ciudad");
            servicio.getReservasPorCiudad().forEach(resultado -> System.out.println(resultado));

        System.out.println("Consulta 10: Clientes frecuentes (Mínimo 2 reservas)");
        servicio.getClientesFrecuentes(2).forEach(System.out::println);
    }
}