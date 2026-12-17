package rs.pethotel.pethotelbackend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;

/**
 * Zivotinja – ljubimac vlasnika ili zivotinja iz azila. Odgovara tabeli "zivotinja".
 */
@Entity
@Table(name = "zivotinja")
public class Zivotinja {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Vise zivotinja -> jedan vlasnik. U bazi je to kolona vlasnik_id.
    // LAZY = vlasnik se ucitava iz baze tek kad pozoves getVlasnik().
    // Moze biti null: zivotinja iz azila nema vlasnika.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vlasnik_id")
    private Vlasnik vlasnik;

    // Vise zivotinja -> jedna vrsta. Obavezno (optional = false).
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "vrsta_id", nullable = false)
    private Vrsta vrsta;

    @Column(name = "ime", nullable = false, length = 50)
    private String ime;

    @Column(name = "rasa", length = 50)
    private String rasa;

    // STRING = u bazu se upisuje tekst "MUZJAK"/"ZENKA".
    // (Podrazumevano bi bio ORDINAL = 0/1, sto se pokvari cim promenis redosled u enum-u.)
    @Enumerated(EnumType.STRING)
    @Column(name = "pol", length = 10)
    private Pol pol;

    // java.time.LocalDate <-> SQL DATE (umesto starog java.util.Date)
    @Column(name = "datum_rodjenja")
    private LocalDate datumRodjenja;

    @Enumerated(EnumType.STRING)
    @Column(name = "status_udomljavanja", nullable = false, length = 25)
    private StatusUdomljavanja statusUdomljavanja = StatusUdomljavanja.NIJE_ZA_UDOMLJAVANJE;

    @Column(name = "napomena")
    private String napomena;

    protected Zivotinja() {
    }

    public Zivotinja(String ime, Vrsta vrsta, Vlasnik vlasnik) {
        this.ime = ime;
        this.vrsta = vrsta;
        this.vlasnik = vlasnik;
    }

    public Long getId() {
        return id;
    }

    public Vlasnik getVlasnik() {
        return vlasnik;
    }

    public void setVlasnik(Vlasnik vlasnik) {
        this.vlasnik = vlasnik;
    }

    public Vrsta getVrsta() {
        return vrsta;
    }

    public void setVrsta(Vrsta vrsta) {
        this.vrsta = vrsta;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getRasa() {
        return rasa;
    }

    public void setRasa(String rasa) {
        this.rasa = rasa;
    }

    public Pol getPol() {
        return pol;
    }

    public void setPol(Pol pol) {
        this.pol = pol;
    }

    public LocalDate getDatumRodjenja() {
        return datumRodjenja;
    }

    public void setDatumRodjenja(LocalDate datumRodjenja) {
        this.datumRodjenja = datumRodjenja;
    }

    public StatusUdomljavanja getStatusUdomljavanja() {
        return statusUdomljavanja;
    }

    public void setStatusUdomljavanja(StatusUdomljavanja statusUdomljavanja) {
        this.statusUdomljavanja = statusUdomljavanja;
    }

    public String getNapomena() {
        return napomena;
    }

    public void setNapomena(String napomena) {
        this.napomena = napomena;
    }
}
