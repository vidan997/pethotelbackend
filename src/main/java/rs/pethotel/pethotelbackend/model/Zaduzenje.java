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
import java.time.LocalDateTime;

@Entity
@Table(name = "zaduzenje")
public class Zaduzenje {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "boravak_id", nullable = false)
    private Boravak boravak;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "zaposleni_id")
    private Zaposleni zaposleni;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usluga_id")
    private Usluga usluga;

    @Enumerated(EnumType.STRING)
    @Column(name = "tip", nullable = false, length = 15)
    private TipZaduzenja tip;

    @Column(name = "zakazano_vreme", nullable = false)
    private LocalDateTime zakazanoVreme;

    @Column(name = "obavljeno", nullable = false)
    private boolean obavljeno = false;

    @Column(name = "obavljeno_vreme")
    private LocalDateTime obavljenoVreme;

    @Column(name = "napomena")
    private String napomena;

    protected Zaduzenje() {
    }

    public Zaduzenje(Boravak boravak, TipZaduzenja tip, LocalDateTime zakazanoVreme) {
        this.boravak = boravak;
        this.tip = tip;
        this.zakazanoVreme = zakazanoVreme;
    }

    public void oznaciKaoObavljeno() {
        this.obavljeno = true;
        this.obavljenoVreme = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public Boravak getBoravak() {
        return boravak;
    }

    public void setBoravak(Boravak boravak) {
        this.boravak = boravak;
    }

    public Zaposleni getZaposleni() {
        return zaposleni;
    }

    public void setZaposleni(Zaposleni zaposleni) {
        this.zaposleni = zaposleni;
    }

    public Usluga getUsluga() {
        return usluga;
    }

    public void setUsluga(Usluga usluga) {
        this.usluga = usluga;
    }

    public TipZaduzenja getTip() {
        return tip;
    }

    public void setTip(TipZaduzenja tip) {
        this.tip = tip;
    }

    public LocalDateTime getZakazanoVreme() {
        return zakazanoVreme;
    }

    public void setZakazanoVreme(LocalDateTime zakazanoVreme) {
        this.zakazanoVreme = zakazanoVreme;
    }

    public boolean isObavljeno() {
        return obavljeno;
    }

    public LocalDateTime getObavljenoVreme() {
        return obavljenoVreme;
    }

    public String getNapomena() {
        return napomena;
    }

    public void setNapomena(String napomena) {
        this.napomena = napomena;
    }
}
