package rs.pethotel.pethotelbackend.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import rs.pethotel.pethotelbackend.model.Vlasnik;

public interface VlasnikRepository extends JpaRepository<Vlasnik, Long> {

    Optional<Vlasnik> findByEmail(String email);
}
