package rs.pethotel.pethotelbackend.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import rs.pethotel.pethotelbackend.model.Vrsta;

public interface VrstaRepository extends JpaRepository<Vrsta, Long> {

    // Spring sam napravi SQL iz imena metode: SELECT ... FROM vrsta WHERE sifra = ?
    Optional<Vrsta> findBySifra(String sifra);
}
