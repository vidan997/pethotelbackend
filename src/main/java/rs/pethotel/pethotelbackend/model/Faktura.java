package rs.pethotel.pethotelbackend.model;

import jakarta.persistence.CascadeType;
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
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Entity
@Table(name = "faktura")
public class Faktura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "vlasnik_id", nullable = false)
    private Vlasnik vlasnik;

    @Column(name = "broj_fakture", nullable = false, unique = true, length = 20)
    private String brojFakture;

    @Column(name = "datum_izdavanja", nullable = false)
    private LocalDate datumIzdavanja = LocalDate.now();

    @Column(name = "osnovica", nullable = false, precision = 12, scale = 2)
    private BigDecimal osnovica = BigDecimal.ZERO;

    @Column(name = "pdv_stopa", nullable = false, precision = 5, scale = 2)
    private BigDecimal pdvStopa = new BigDecimal("20.00");

    @Column(name = "pdv", nullable = false, precision = 12, scale = 2)
    private BigDecimal pdv = BigDecimal.ZERO;

    @Column(name = "ukupno", nullable = false, precision = 12, scale = 2)
    private BigDecimal ukupno = BigDecimal.ZERO;

    @Enumerated(EnumType.STRING)
    @Column(name = "status_placanja", nullable = false, length = 15)
    private StatusPlacanja statusPlacanja = StatusPlacanja.NEPLACENA;

    @OneToMany(mappedBy = "faktura", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<StavkaFakture> stavke = new ArrayList<>();

    protected Faktura() {
    }

    public Faktura(Vlasnik vlasnik, String brojFakture) {
        this.vlasnik = vlasnik;
        this.brojFakture = brojFakture;
    }

    public void dodajStavku(StavkaFakture stavka) {
        stavke.add(stavka);
        stavka.setFaktura(this);
    }

    public void ukloniStavku(StavkaFakture stavka) {
        stavke.remove(stavka);
        stavka.setFaktura(null);
    }

    public Long getId() {
        return id;
    }

    public Vlasnik getVlasnik() {
        return vlasnik;
    }

    public String getBrojFakture() {
        return brojFakture;
    }

    public LocalDate getDatumIzdavanja() {
        return datumIzdavanja;
    }

    public void setDatumIzdavanja(LocalDate datumIzdavanja) {
        this.datumIzdavanja = datumIzdavanja;
    }

    public BigDecimal getOsnovica() {
        return osnovica;
    }

    public void setOsnovica(BigDecimal osnovica) {
        this.osnovica = osnovica;
    }

    public BigDecimal getPdvStopa() {
        return pdvStopa;
    }

    public void setPdvStopa(BigDecimal pdvStopa) {
        this.pdvStopa = pdvStopa;
    }

    public BigDecimal getPdv() {
        return pdv;
    }

    public void setPdv(BigDecimal pdv) {
        this.pdv = pdv;
    }

    public BigDecimal getUkupno() {
        return ukupno;
    }

    public void setUkupno(BigDecimal ukupno) {
        this.ukupno = ukupno;
    }

    public StatusPlacanja getStatusPlacanja() {
        return statusPlacanja;
    }

    public void setStatusPlacanja(StatusPlacanja statusPlacanja) {
        this.statusPlacanja = statusPlacanja;
    }

    public List<StavkaFakture> getStavke() {
        return Collections.unmodifiableList(stavke);
    }
}
