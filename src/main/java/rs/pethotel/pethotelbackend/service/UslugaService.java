package rs.pethotel.pethotelbackend.service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import rs.pethotel.pethotelbackend.dto.UslugaDto;
import rs.pethotel.pethotelbackend.model.KategorijaUsluge;
import rs.pethotel.pethotelbackend.repository.UslugaRepository;

@Service
@Transactional(readOnly = true)
public class UslugaService {

    private final UslugaRepository uslugaRepository;

    public UslugaService(UslugaRepository uslugaRepository) {
        this.uslugaRepository = uslugaRepository;
    }

    public List<UslugaDto> aktivneUsluge() {
        return uslugaRepository.findByAktivnaTrueOrderByKategorijaAscNazivAsc()
                .stream()
                .map(UslugaDto::from)
                .toList();
    }

    public List<UslugaDto> aktivneUslugePoKategoriji(KategorijaUsluge kategorija) {
        return uslugaRepository.findByKategorijaAndAktivnaTrue(kategorija)
                .stream()
                .map(UslugaDto::from)
                .toList();
    }
}
