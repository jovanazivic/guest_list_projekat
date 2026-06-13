package rs.ac.singidunum.guestlist.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

// Ova klasa predstavlja tabelu "guest" u bazi - svaki red je jedan gost na venčanju
@Entity(name = "guest")
@NoArgsConstructor
@Getter
@Setter
public class Guest {

    // Primarni ključ tabele gostiju
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer guestId;

    // Ime gosta je obavezno
    @Column(nullable = false)
    private String firstName;

    // Prezime gosta je obavezno
    @Column(nullable = false)
    private String lastName;

    // Telefon nije obavezan - može biti null
    private String phone;

    // RSVP status može biti: "PENDING" (čeka odgovor), "CONFIRMED" (dolazi), "DECLINED" (ne dolazi)
    // Podrazumevano je PENDING kada dodamo novog gosta
    @Column(nullable = false)
    private String rsvpStatus;

    // Napomena je opciona - može sadržati dijetu, alergije ili slično
    private String note;

    // Ovo je relacija sa tabelom stolova - jedan gost sedi za jednim stolom (ili ni jednim)
    // @ManyToOne jer više gostiju može biti za istim stolom
    // optional = true znači da gost ne mora biti dodeljen stolu (nullable FK)
    @ManyToOne(optional = true)
    @JoinColumn(name = "table_id")
    private SeatingTable seatingTable;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    // Soft delete - isto kao kod stolova
    @JsonIgnore
    private LocalDateTime deletedAt;
}
