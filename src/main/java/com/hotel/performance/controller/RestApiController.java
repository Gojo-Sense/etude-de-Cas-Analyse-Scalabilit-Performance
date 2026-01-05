package com.hotel.performance.controller;

import com.hotel.performance.model.Reservation;
import com.hotel.performance.service.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rest") // chemin d'API, pas de chemin système
public class RestApiController {

    @Autowired
    private HotelService hotelService;

    @PostMapping("/reservations") // endpoint REST
    public Reservation createReservation(@RequestBody Reservation reservation, @RequestParam Long clientId,
            @RequestParam Long chambreId) {
        return hotelService.createReservation(reservation, clientId, chambreId);
    }

    @GetMapping("/reservations/{id}") // endpoint REST
    public Reservation getReservation(@PathVariable Long id) {
        return hotelService.getReservation(id);
    }

    @GetMapping("/reservations") // endpoint REST
    public List<Reservation> getAllReservations() {
        return hotelService.getAllReservations();
    }

    @PutMapping("/reservations/{id}") // endpoint REST
    public Reservation updateReservation(@PathVariable Long id, @RequestBody Reservation reservation) {
        return hotelService.updateReservation(id, reservation);
    }

    @DeleteMapping("/reservations/{id}") // endpoint REST
    public void deleteReservation(@PathVariable Long id) {
        hotelService.deleteReservation(id);
    }
}
