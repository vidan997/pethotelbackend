package rs.pethotel.pethotelbackend.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import rs.pethotel.pethotelbackend.model.KategorijaUsluge;
import rs.pethotel.pethotelbackend.model.Usluga;

public interface UslugaRepository extends JpaRepository<Usluga, Long> {

    List<Usluga> findByAktivnaTrueOrderByKategorijaAscNazivAsc();

    List<Usluga> findByKategorijaAndAktivnaTrue(KategorijaUsluge kategorija);
}
