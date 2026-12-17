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

@Entity
@Table(name = "boravak")
public class Boravak {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "zivotinja_id", nullable = false)
    private Zivotinja zivotinja;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "smestaj_id", nullable = false)
    private Smestaj smestaj;

    @Column(name = "datum_dolaska", nullable = false)
    private LocalDate datumDolaska;

    @Column(name = "datum_odlaska")
    private LocalDate datumOdlaska;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 15)
    private StatusBoravka status = StatusBoravka.REZERVISAN;

    protected Boravak() {
    }

    public Boravak(Zivotinja zivotinja, Smestaj smestaj, LocalDate datumDolaska, LocalDate datumOdlaska) {
        this.zivotinja = zivotinja;
        this.smestaj = smestaj;
        this.datumDolaska = datumDolaska;
        this.datumOdlaska = datumOdlaska;
    }

    public Long getId() {
        return id;
    }

    public Zivotinja getZivotinja() {
        return zivotinja;
    }

    public void setZivotinja(Zivotinja zivotinja) {
        this.zivotinja = zivotinja;
    }

    public Smestaj getSmestaj() {
        return smestaj;
    }

    public void setSmestaj(Smestaj smestaj) {
        this.smestaj = smestaj;
    }

    public LocalDate getDatumDolaska() {
        return datumDolaska;
    }

    public void setDatumDolaska(LocalDate datumDolaska) {
        this.datumDolaska = datumDolaska;
    }

    public LocalDate getDatumOdlaska() {
        return datumOdlaska;
    }

    public void setDatumOdlaska(LocalDate datumOdlaska) {
        this.datumOdlaska = datumOdlaska;
    }

    public StatusBoravka getStatus() {
        return status;
    }

    public void setStatus(StatusBoravka status) {
        this.status = status;
    }
}
