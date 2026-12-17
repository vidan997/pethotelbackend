package rs.pethotel.pethotelbackend.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import rs.pethotel.pethotelbackend.model.UlogaZaposlenog;
import rs.pethotel.pethotelbackend.model.Zaposleni;

public interface ZaposleniRepository extends JpaRepository<Zaposleni, Long> {

    List<Zaposleni> findByAktivanTrue();

    List<Zaposleni> findByUlogaAndAktivanTrue(UlogaZaposlenog uloga);
}
