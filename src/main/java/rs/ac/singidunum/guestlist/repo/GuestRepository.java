package rs.ac.singidunum.guestlist.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import rs.ac.singidunum.guestlist.entity.Guest;

import java.util.List;
import java.util.Optional;

@Repository
public interface GuestRepository extends JpaRepository<Guest, Integer> {

    // Vraćam sve goste koji nisu obrisani
    List<Guest> findAllByDeletedAtIsNull();

    // Tražim jednog gosta po ID-ju, samo ako nije obrisan
    Optional<Guest> findOneByGuestIdAndDeletedAtIsNull(Integer id);

    // Koristim ovo da pronađem sve goste koji sede za određenim stolom
    // Spring Data JPA prevodi "SeatingTable" -> polje seatingTable, "TableId" -> polje tableId
    List<Guest> findAllBySeatingTableTableIdAndDeletedAtIsNull(Integer tableId);

    // Brojim goste za određeni sto - koristim to da popunim guestCount u SeatingTable
    Integer countBySeatingTableTableIdAndDeletedAtIsNull(Integer tableId);
}
