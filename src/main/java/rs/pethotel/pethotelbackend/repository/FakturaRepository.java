package rs.pethotel.pethotelbackend.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import rs.pethotel.pethotelbackend.model.Faktura;

public interface FakturaRepository extends JpaRepository<Faktura, Long> {

    List<Faktura> findByVlasnikIdOrderByDatumIzdavanjaDesc(Long vlasnikId);

    Optional<Faktura> findByBrojFakture(String brojFakture);
}
