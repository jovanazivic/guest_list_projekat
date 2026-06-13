package rs.ac.singidunum.guestlist.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import rs.ac.singidunum.guestlist.entity.Guest;
import rs.ac.singidunum.guestlist.entity.SeatingTable;
import rs.ac.singidunum.guestlist.repo.GuestRepository;
import rs.ac.singidunum.guestlist.repo.SeatingTableRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

// @Service označava da je ova klasa servisni sloj - ovde pišem poslovnu logiku
@Service
// @RequiredArgsConstructor generiše konstruktor koji ubacuje zavisnosti (dependency injection)
@RequiredArgsConstructor
public class SeatingTableService {

    private final SeatingTableRepository repository;
    // Trebam i GuestRepository da bih znala koliko gostiju sedi za svakim stolom
    private final GuestRepository guestRepository;

    public List<SeatingTable> getAll() {
        List<SeatingTable> tables = repository.findAllByDeletedAtIsNull();
        // Za svaki sto, pitam bazu koliko gostiju je raspoređeno za njim
        for (SeatingTable table : tables) {
            table.setGuestCount(guestRepository.countBySeatingTableTableIdAndDeletedAtIsNull(table.getTableId()));
        }
        return tables;
    }

    public Optional<SeatingTable> getById(Integer id) {
        Optional<SeatingTable> table = repository.findOneByTableIdAndDeletedAtIsNull(id);
        // Popunjavam guestCount i za pojedinačni sto
        table.ifPresent(t ->
            t.setGuestCount(guestRepository.countBySeatingTableTableIdAndDeletedAtIsNull(t.getTableId()))
        );
        return table;
    }

    public SeatingTable create(SeatingTable entity) {
        // Pravim novi objekat da ne bi slučajno sačuvala polja koja ne treba
        SeatingTable table = new SeatingTable();
        table.setName(entity.getName());
        table.setCapacity(entity.getCapacity());
        table.setCreatedAt(LocalDateTime.now());
        return repository.save(table);
    }

    public SeatingTable update(Integer id, SeatingTable entity) {
        SeatingTable table = getById(id).orElseThrow();
        table.setName(entity.getName());
        table.setCapacity(entity.getCapacity());
        table.setUpdatedAt(LocalDateTime.now());
        return repository.save(table);
    }

    public void deleteById(Integer id) {
        SeatingTable table = getById(id).orElseThrow();
        // Kada brišem sto, automatski uklanjam raspored za sve goste koji sede za njim
        // da ne bi ostali gosti sa referencom na obrisan sto
        List<Guest> guests = guestRepository.findAllBySeatingTableTableIdAndDeletedAtIsNull(id);
        for (Guest guest : guests) {
            guest.setSeatingTable(null);
            guestRepository.save(guest);
        }
        // Soft delete - samo beležim vreme brisanja, ne brišem red iz baze
        table.setDeletedAt(LocalDateTime.now());
        repository.save(table);
    }
}
