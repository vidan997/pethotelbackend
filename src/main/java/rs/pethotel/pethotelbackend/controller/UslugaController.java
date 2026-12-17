package rs.pethotel.pethotelbackend.controller;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import rs.pethotel.pethotelbackend.dto.UslugaDto;
import rs.pethotel.pethotelbackend.model.KategorijaUsluge;
import rs.pethotel.pethotelbackend.service.UslugaService;

@RestController
@RequestMapping("/api/usluge")
public class UslugaController {

    private final UslugaService uslugaService;

    public UslugaController(UslugaService uslugaService) {
        this.uslugaService = uslugaService;
    }

    @GetMapping
    public List<UslugaDto> sveUsluge(@RequestParam(required = false) KategorijaUsluge kategorija) {
        if (kategorija == null) {
            return uslugaService.aktivneUsluge();
        }
        return uslugaService.aktivneUslugePoKategoriji(kategorija);
    }
}
