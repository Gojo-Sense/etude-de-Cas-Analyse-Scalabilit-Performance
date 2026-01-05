package com.hotel.performance.controller;

import com.hotel.performance.model.Client;
import com.hotel.performance.service.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rest") // chemin d'API, pas de chemin système
public class ClientController {

    @Autowired
    private HotelService hotelService;

    @PostMapping("/clients") // endpoint REST
    public Client createClient(@RequestBody Client client) {
        return hotelService.createClient(client);
    }
}
