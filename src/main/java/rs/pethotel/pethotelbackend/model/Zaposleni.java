package rs.pethotel.pethotelbackend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "zaposleni")
public class Zaposleni {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ime", nullable = false, length = 50)
    private String ime;

    @Column(name = "prezime", nullable = false, length = 50)
    private String prezime;

    @Enumerated(EnumType.STRING)
    @Column(name = "uloga", nullable = false, length = 20)
    private UlogaZaposlenog uloga;

    @Column(name = "telefon", length = 30)
    private String telefon;

    @Column(name = "email", unique = true, length = 100)
    private String email;

    @Column(name = "aktivan", nullable = false)
    private boolean aktivan = true;

    protected Zaposleni() {
    }

    public Zaposleni(String ime, String prezime, UlogaZaposlenog uloga) {
        this.ime = ime;
        this.prezime = prezime;
        this.uloga = uloga;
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

    public UlogaZaposlenog getUloga() {
        return uloga;
    }

    public void setUloga(UlogaZaposlenog uloga) {
        this.uloga = uloga;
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

    public boolean isAktivan() {
        return aktivan;
    }

    public void setAktivan(boolean aktivan) {
        this.aktivan = aktivan;
    }
}
