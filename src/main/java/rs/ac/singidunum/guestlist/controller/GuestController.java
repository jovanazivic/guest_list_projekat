package rs.ac.singidunum.guestlist.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rs.ac.singidunum.guestlist.entity.Guest;
import rs.ac.singidunum.guestlist.service.GuestService;

import java.util.List;

@RestController
@RequestMapping(path = "/api/guest")
@CrossOrigin
@RequiredArgsConstructor
public class GuestController {

    private final GuestService service;

    // GET /api/guest - vraćam listu svih gostiju
    @GetMapping
    public List<Guest> getGuests() {
        return service.getAll();
    }

    // GET /api/guest/{id} - vraćam jednog gosta po ID-ju
    @GetMapping(path = "/{id}")
    public ResponseEntity<Guest> getGuestById(@PathVariable Integer id) {
        return ResponseEntity.of(service.getById(id));
    }

    // POST /api/guest - dodajem novog gosta na listu
    @PostMapping
    public Guest createGuest(@RequestBody Guest entity) {
        return service.create(entity);
    }

    // PUT /api/guest/{id} - ažuriram podatke o gostu (ime, RSVP status, sto...)
    @PutMapping(path = "/{id}")
    public Guest updateGuest(@PathVariable Integer id, @RequestBody Guest entity) {
        return service.update(id, entity);
    }

    // DELETE /api/guest/{id} - uklanjam gosta sa liste (soft delete)
    @DeleteMapping(path = "/{id}")
    @ResponseStatus(code = HttpStatus.NO_CONTENT)
    public void deleteGuest(@PathVariable Integer id) {
        service.deleteById(id);
    }
}
