package rs.pethotel.pethotelbackend.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import rs.pethotel.pethotelbackend.model.StatusUdomljavanja;
import rs.pethotel.pethotelbackend.model.Zivotinja;

public interface ZivotinjaRepository extends JpaRepository<Zivotinja, Long> {

    // Sve zivotinje jednog vlasnika:  ... WHERE vlasnik_id = ?
    List<Zivotinja> findByVlasnikId(Long vlasnikId);

    // Za javni sajt (udomljavanje):  ... WHERE status_udomljavanja = ?
    List<Zivotinja> findByStatusUdomljavanja(StatusUdomljavanja status);
}
