package rs.pethotel.pethotelbackend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Vlasnik ljubimca. Odgovara tabeli "vlasnik".
 *
 * Namerno NEMA listu zivotinja (@OneToMany). Veza se cita sa druge strane:
 * zivotinja zna svog vlasnika, a "sve zivotinje vlasnika" dobijas preko
 * ZivotinjaRepository.findByVlasnikId(...). Tako izbegavas beskonacne petlje
 * u JSON-u i nepotrebno ucitavanje.
 */
@Entity
@Table(name = "vlasnik")
public class Vlasnik {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ime", nullable = false, length = 50)
    private String ime;

    @Column(name = "prezime", nullable = false, length = 50)
    private String prezime;

    @Column(name = "telefon", nullable = false, length = 30)
    private String telefon;

    @Column(name = "email", unique = true, length = 100)
    private String email;

    @Column(name = "adresa", length = 200)
    private String adresa;

    protected Vlasnik() {
    }

    public Vlasnik(String ime, String prezime, String telefon) {
        this.ime = ime;
        this.prezime = prezime;
        this.telefon = telefon;
    }

    public Long getId() {
        return id;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAdresa() {
        return adresa;
    }

    public void setAdresa(String adresa) {
        this.adresa = adresa;
    }
}
