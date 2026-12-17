package rs.pethotel.pethotelbackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rs.pethotel.pethotelbackend.model.StavkaFakture;

public interface StavkaFaktureRepository extends JpaRepository<StavkaFakture, Long> {

    boolean existsByZaduzenjeId(Long zaduzenjeId);
}
