package rs.ac.singidunum.guestlist.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import rs.ac.singidunum.guestlist.entity.Guest;
import rs.ac.singidunum.guestlist.repo.GuestRepository;
import rs.ac.singidunum.guestlist.repo.SeatingTableRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GuestService {

    private final GuestRepository repository;
    // Trebam SeatingTableRepository da bih pronašla sto koji gost bira
    private final SeatingTableRepository tableRepository;

    public List<Guest> getAll() {
        return repository.findAllByDeletedAtIsNull();
    }

    public Optional<Guest> getById(Integer id) {
        return repository.findOneByGuestIdAndDeletedAtIsNull(id);
    }

    public Guest create(Guest entity) {
        Guest guest = new Guest();
        guest.setFirstName(entity.getFirstName());
        guest.setLastName(entity.getLastName());
        guest.setPhone(entity.getPhone());
        // Ako RSVP status nije poslat, postavljam "PENDING" kao podrazumevani
        guest.setRsvpStatus(entity.getRsvpStatus() != null ? entity.getRsvpStatus() : "PENDING");
        guest.setNote(entity.getNote());
        // Dodelujem sto samo ako je poslat ID stola i taj sto postoji u bazi
        if (entity.getSeatingTable() != null && entity.getSeatingTable().getTableId() != null) {
            tableRepository.findOneByTableIdAndDeletedAtIsNull(entity.getSeatingTable().getTableId())
                    .ifPresent(guest::setSeatingTable);
        }
        guest.setCreatedAt(LocalDateTime.now());
        return repository.save(guest);
    }

    public Guest update(Integer id, Guest entity) {
        Guest guest = getById(id).orElseThrow();
        guest.setFirstName(entity.getFirstName());
        guest.setLastName(entity.getLastName());
        guest.setPhone(entity.getPhone());
        guest.setRsvpStatus(entity.getRsvpStatus());
        guest.setNote(entity.getNote());
        // Ažuriram raspored za stolom - ako je null, znači da gost nema dodeljen sto
        if (entity.getSeatingTable() != null && entity.getSeatingTable().getTableId() != null) {
            tableRepository.findOneByTableIdAndDeletedAtIsNull(entity.getSeatingTable().getTableId())
                    .ifPresent(guest::setSeatingTable);
        } else {
            guest.setSeatingTable(null);
        }
        guest.setUpdatedAt(LocalDateTime.now());
        return repository.save(guest);
    }

    public void deleteById(Integer id) {
        Guest guest = getById(id).orElseThrow();
        // Soft delete - gost nije fizički obrisan iz baze, samo je označen kao obrisan
        guest.setDeletedAt(LocalDateTime.now());
        repository.save(guest);
    }
}
