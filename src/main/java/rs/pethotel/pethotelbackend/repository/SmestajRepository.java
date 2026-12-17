package rs.pethotel.pethotelbackend.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import rs.pethotel.pethotelbackend.model.Smestaj;

public interface SmestajRepository extends JpaRepository<Smestaj, Long> {

    List<Smestaj> findByVrstaIdAndAktivanTrue(Long vrstaId);

    Optional<Smestaj> findByOznaka(String oznaka);
}
