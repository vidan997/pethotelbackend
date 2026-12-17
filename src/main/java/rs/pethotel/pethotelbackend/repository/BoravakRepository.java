package rs.pethotel.pethotelbackend.repository;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import rs.pethotel.pethotelbackend.model.Boravak;
import rs.pethotel.pethotelbackend.model.StatusBoravka;

public interface BoravakRepository extends JpaRepository<Boravak, Long> {

    List<Boravak> findByZivotinjaIdOrderByDatumDolaskaDesc(Long zivotinjaId);

    List<Boravak> findByStatus(StatusBoravka status);

    @Query("""
            SELECT COUNT(b) > 0 FROM Boravak b
            WHERE b.smestaj.id = :smestajId
              AND b.status <> :otkazan
              AND b.datumDolaska < :doDatuma
              AND (b.datumOdlaska IS NULL OR b.datumOdlaska > :odDatuma)
            """)
    boolean postojiPreklapanje(@Param("smestajId") Long smestajId,
                               @Param("odDatuma") LocalDate odDatuma,
                               @Param("doDatuma") LocalDate doDatuma,
                               @Param("otkazan") StatusBoravka otkazan);
}
