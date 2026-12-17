package rs.pethotel.pethotelbackend.model;

/** Vrednosti moraju biti iste kao u CHECK pravilu kolone "status_udomljavanja". */
public enum StatusUdomljavanja {
    NIJE_ZA_UDOMLJAVANJE, // ljubimac nekog vlasnika, samo je na cuvanju
    ZA_UDOMLJAVANJE,      // zivotinja iz azila – prikazuje se na javnom sajtu
    UDOMLJENA             // nasla dom
}
