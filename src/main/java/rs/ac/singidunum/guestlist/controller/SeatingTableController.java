package rs.ac.singidunum.guestlist.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rs.ac.singidunum.guestlist.entity.SeatingTable;
import rs.ac.singidunum.guestlist.service.SeatingTableService;

import java.util.List;

// @RestController znači da sve metode vraćaju JSON odgovor automatski
// @RequestMapping definiše osnovnu putanju za sve rute ovog kontrolera
// @CrossOrigin dozvoljava zahteve sa frontenda koji se izvršava na istom serveru
@RestController
@RequestMapping(path = "/api/table")
@CrossOrigin
@RequiredArgsConstructor
public class SeatingTableController {

    private final SeatingTableService service;

    // GET /api/table - vraćam listu svih stolova
    @GetMapping
    public List<SeatingTable> getTables() {
        return service.getAll();
    }

    // GET /api/table/{id} - vraćam jedan sto po ID-ju; ako ne postoji, Spring vraća 404
    @GetMapping(path = "/{id}")
    public ResponseEntity<SeatingTable> getTableById(@PathVariable Integer id) {
        return ResponseEntity.of(service.getById(id));
    }

    // POST /api/table - kreiram novi sto; Spring čita JSON iz tela zahteva (@RequestBody)
    @PostMapping
    public SeatingTable createTable(@RequestBody SeatingTable entity) {
        return service.create(entity);
    }

    // PUT /api/table/{id} - ažuriram postojeći sto
    @PutMapping(path = "/{id}")
    public SeatingTable updateTable(@PathVariable Integer id, @RequestBody SeatingTable entity) {
        return service.update(id, entity);
    }

    // DELETE /api/table/{id} - brišem sto; vraćam 204 No Content jer nema tela odgovora
    @DeleteMapping(path = "/{id}")
    @ResponseStatus(code = HttpStatus.NO_CONTENT)
    public void deleteTable(@PathVariable Integer id) {
        service.deleteById(id);
    }
}
