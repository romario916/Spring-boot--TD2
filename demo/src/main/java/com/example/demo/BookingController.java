package com.example.demo;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/booking")
public class BookingController {
    // Liste stockée en mémoire vive (RAM)
    private final List<Reservation> dbBookings = Collections.synchronizedList(new ArrayList<>());

    // a. GET /booking
    @GetMapping
    public List<Reservation> getAllBookings() {
        return dbBookings;
    }

    // b. c. d. POST /booking
    @PostMapping
    public ResponseEntity<?> createBooking(@Valid @RequestBody Reservation newBooking) {
        
        // c. Vérification de la disponibilité (Chambre + Date)
        boolean estDejaReservee = dbBookings.stream().anyMatch(b -> 
            b.getNumeroChambre() == newBooking.getNumeroChambre() && 
            b.getDateReservation().equals(newBooking.getDateReservation())
        );

        if (estDejaReservee) {
            // Utilisation du code 409 Conflict pour une chambre déjà prise
            return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body("La chambre " + newBooking.getNumeroChambre() + " n'est plus disponible pour cette date.");
        }

        
        dbBookings.add(newBooking);
        
        
        return ResponseEntity.ok(dbBookings);
    }
}
