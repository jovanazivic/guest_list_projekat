package rs.ac.singidunum.guestlist.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

// Koristim @Entity da označim da ova klasa predstavlja tabelu "seating_table" u bazi podataka
@Entity(name = "seating_table")
// Lombok anotacije mi generišu getere, setere i prazan konstruktor automatski
@NoArgsConstructor
@Getter
@Setter
public class SeatingTable {

    // Primarni ključ - baza sama povećava ID za svaki novi sto
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer tableId;

    // Naziv stola je obavezan (na primer "Sto porodice" ili "Sto prijatelja")
    @Column(nullable = false)
    private String name;

    // Kapacitet označava koliko gostiju može da sedi za ovim stolom
    @Column(nullable = false)
    private Integer capacity;

    // @Transient znači da ovo polje NIJE kolona u bazi - popunjavam ga u servisu
    // i služi da frontenu pokažem koliko gostiju je trenutno raspoređeno za ovaj sto
    @Transient
    private Integer guestCount;

    // Čuvam kada je sto napravljen - koristim to za sortiranje i evidenciju
    @Column(nullable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    // Koristim "meko brisanje" (soft delete) - umesto da brišem red iz baze,
    // samo beležim kada je obrisan; @JsonIgnore sprečava da se ovo polje vrati u odgovoru
    @JsonIgnore
    private LocalDateTime deletedAt;
}
