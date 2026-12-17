package rs.pethotel.pethotelbackend.dto;

import java.math.BigDecimal;
import rs.pethotel.pethotelbackend.model.KategorijaUsluge;
import rs.pethotel.pethotelbackend.model.Usluga;

public record UslugaDto(
        Long id,
        String naziv,
        KategorijaUsluge kategorija,
        BigDecimal cena
) {

    public static UslugaDto from(Usluga usluga) {
        return new UslugaDto(
                usluga.getId(),
                usluga.getNaziv(),
                usluga.getKategorija(),
                usluga.getCena()
        );
    }
}
