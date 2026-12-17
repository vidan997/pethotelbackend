package rs.pethotel.pethotelbackend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;

@Entity
@Table(name = "stavka_fakture")
public class StavkaFakture {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "faktura_id", nullable = false)
    private Faktura faktura;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "boravak_id")
    private Boravak boravak;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "zaduzenje_id", unique = true)
    private Zaduzenje zaduzenje;

    @Column(name = "opis", nullable = false, length = 200)
    private String opis;

    @Column(name = "kolicina", nullable = false)
    private Integer kolicina;

    @Column(name = "jedinicna_cena", nullable = false, precision = 10, scale = 2)
    private BigDecimal jedinicnaCena;

    @Column(name = "iznos", nullable = false, precision = 12, scale = 2)
    private BigDecimal iznos;

    protected StavkaFakture() {
    }

    public StavkaFakture(String opis, int kolicina, BigDecimal jedinicnaCena) {
        this.opis = opis;
        this.kolicina = kolicina;
        this.jedinicnaCena = jedinicnaCena;
        this.iznos = jedinicnaCena.multiply(BigDecimal.valueOf(kolicina));
    }

    public Long getId() {
        return id;
    }

    public Faktura getFaktura() {
        return faktura;
    }

    void setFaktura(Faktura faktura) {
        this.faktura = faktura;
    }

    public Boravak getBoravak() {
        return boravak;
    }

    public void setBoravak(Boravak boravak) {
        this.boravak = boravak;
    }

    public Zaduzenje getZaduzenje() {
        return zaduzenje;
    }

    public void setZaduzenje(Zaduzenje zaduzenje) {
        this.zaduzenje = zaduzenje;
    }

    public String getOpis() {
        return opis;
    }

    public Integer getKolicina() {
        return kolicina;
    }

    public BigDecimal getJedinicnaCena() {
        return jedinicnaCena;
    }

    public BigDecimal getIznos() {
        return iznos;
    }
}
