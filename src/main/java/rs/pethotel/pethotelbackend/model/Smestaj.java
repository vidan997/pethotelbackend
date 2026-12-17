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
import java.math.BigDecimal;

@Entity
@Table(name = "smestaj")
public class Smestaj {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "vrsta_id", nullable = false)
    private Vrsta vrsta;

    @Column(name = "oznaka", nullable = false, unique = true, length = 20)
    private String oznaka;

    @Enumerated(EnumType.STRING)
    @Column(name = "tip", nullable = false, length = 10)
    private TipSmestaja tip;

    @Column(name = "cena_po_noci", nullable = false, precision = 10, scale = 2)
    private BigDecimal cenaPoNoci;

    @Column(name = "aktivan", nullable = false)
    private boolean aktivan = true;

    protected Smestaj() {
    }

    public Smestaj(String oznaka, TipSmestaja tip, Vrsta vrsta, BigDecimal cenaPoNoci) {
        this.oznaka = oznaka;
        this.tip = tip;
        this.vrsta = vrsta;
        this.cenaPoNoci = cenaPoNoci;
    }

    public Long getId() {
        return id;
    }

    public Vrsta getVrsta() {
        return vrsta;
    }

    public void setVrsta(Vrsta vrsta) {
        this.vrsta = vrsta;
    }

    public String getOznaka() {
        return oznaka;
    }

    public void setOznaka(String oznaka) {
        this.oznaka = oznaka;
    }

    public TipSmestaja getTip() {
        return tip;
    }

    public void setTip(TipSmestaja tip) {
        this.tip = tip;
    }

    public BigDecimal getCenaPoNoci() {
        return cenaPoNoci;
    }

    public void setCenaPoNoci(BigDecimal cenaPoNoci) {
        this.cenaPoNoci = cenaPoNoci;
    }

    public boolean isAktivan() {
        return aktivan;
    }

    public void setAktivan(boolean aktivan) {
        this.aktivan = aktivan;
    }
}
