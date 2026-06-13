package rs.ac.singidunum.guestlist.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import rs.ac.singidunum.guestlist.entity.SeatingTable;

import java.util.List;
import java.util.Optional;

// Spring Data JPA automatski generiše SQL upite na osnovu naziva metoda
@Repository
public interface SeatingTableRepository extends JpaRepository<SeatingTable, Integer> {

    // Vraćam samo stolove koji nisu obrisani (deletedAt je null)
    List<SeatingTable> findAllByDeletedAtIsNull();

    // Tražim jedan sto po ID-ju, ali samo ako nije obrisan
    Optional<SeatingTable> findOneByTableIdAndDeletedAtIsNull(Integer id);
}
