package com.pr.spring.finalex.controller;

import com.pr.spring.finalex.model.Reservation;
import com.pr.spring.finalex.repository.ReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/reservations")
public class ReservationRestController {

    @Autowired
    private ReservationRepository reservationRepo;

    // GET all
    @GetMapping
    public List<Reservation> getAllReservations() {
        return reservationRepo.findAll();
    }

    // GET by ID
    @GetMapping("/{id}")
    public Optional<Reservation> getReservation(@PathVariable String id) {
        return reservationRepo.findById(id);
    }

    // POST
    @PostMapping
    public Reservation createReservation(@RequestBody Reservation reservation) {
        return reservationRepo.save(reservation);
    }

    // PUT
    @PutMapping("/{id}")
    public Reservation updateReservation(@PathVariable String id, @RequestBody Reservation updated) {
        return reservationRepo.findById(id)
                .map(res -> {
                    res.setDetails(updated.getDetails());
                    res.setTicketNumber(updated.getTicketNumber());
                    res.setDate(updated.getDate());
                    return reservationRepo.save(res);
                })
                .orElseGet(() -> {
                    updated.setId(id);
                    return reservationRepo.save(updated);
                });
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void deleteReservation(@PathVariable String id) {
        reservationRepo.deleteById(id);
    }
}
