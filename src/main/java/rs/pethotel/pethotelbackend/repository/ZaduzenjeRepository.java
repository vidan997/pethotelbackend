package rs.pethotel.pethotelbackend.repository;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import rs.pethotel.pethotelbackend.model.Zaduzenje;

public interface ZaduzenjeRepository extends JpaRepository<Zaduzenje, Long> {

    List<Zaduzenje> findByBoravakIdOrderByZakazanoVremeAsc(Long boravakId);

    List<Zaduzenje> findByZaposleniIdAndObavljenoFalseOrderByZakazanoVremeAsc(Long zaposleniId);

    List<Zaduzenje> findByZakazanoVremeBetweenOrderByZakazanoVremeAsc(LocalDateTime od, LocalDateTime doVremena);
}
