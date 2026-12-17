package rs.pethotel.pethotelbackend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;

@Entity
@Table(name = "usluga")
public class Usluga {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "naziv", nullable = false, unique = true, length = 100)
    private String naziv;

    @Enumerated(EnumType.STRING)
    @Column(name = "kategorija", nullable = false, length = 20)
    private KategorijaUsluge kategorija;

    @Column(name = "cena", nullable = false, precision = 10, scale = 2)
    private BigDecimal cena;

    @Column(name = "aktivna", nullable = false)
    private boolean aktivna = true;

    protected Usluga() {
    }

    public Usluga(String naziv, KategorijaUsluge kategorija, BigDecimal cena) {
        this.naziv = naziv;
        this.kategorija = kategorija;
        this.cena = cena;
    }

    public Long getId() {
        return id;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public KategorijaUsluge getKategorija() {
        return kategorija;
    }

    public void setKategorija(KategorijaUsluge kategorija) {
        this.kategorija = kategorija;
    }

    public BigDecimal getCena() {
        return cena;
    }

    public void setCena(BigDecimal cena) {
        this.cena = cena;
    }

    public boolean isAktivna() {
        return aktivna;
    }

    public void setAktivna(boolean aktivna) {
        this.aktivna = aktivna;
    }
}
