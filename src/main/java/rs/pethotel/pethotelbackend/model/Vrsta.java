package rs.pethotel.pethotelbackend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Sifarnik vrsta zivotinja (PAS, MACKA...).
 * Odgovara tabeli "vrsta" iz V1__init.sql.
 */
@Entity
@Table(name = "vrsta")
public class Vrsta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // ID pravi baza (GENERATED ALWAYS AS IDENTITY)
    private Long id;

    @Column(name = "sifra", nullable = false, unique = true, length = 20)
    private String sifra;

    @Column(name = "naziv", nullable = false, length = 100)
    private String naziv;

    // JPA (Hibernate) zahteva prazan konstruktor da bi mogao da napravi objekat iz reda u bazi.
    protected Vrsta() {
    }

    public Vrsta(String sifra, String naziv) {
        this.sifra = sifra;
        this.naziv = naziv;
    }

    public Long getId() {
        return id;
    }

    public String getSifra() {
        return sifra;
    }

    public void setSifra(String sifra) {
        this.sifra = sifra;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }
}
