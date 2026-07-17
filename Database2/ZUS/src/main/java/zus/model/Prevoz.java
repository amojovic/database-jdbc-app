package zus.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Date;

public class Prevoz {
    private final int prevozID;
    private int brojPutnika;
    private LocalDate datumPolazak;
    private LocalTime vremePolazak;
    private int planetaID;
    private int korisnikID;
    private int cenaPrevoza;
    public Prevoz(int prevozID, int brojPutnika, LocalDate datumPolazak, LocalTime vremePolazak, int planetaID, int korisnikID, int cenaPrevoza) {
        this.prevozID = prevozID;
        this.brojPutnika = brojPutnika;
        this.datumPolazak = datumPolazak;
        this.vremePolazak = vremePolazak;
        this.planetaID = planetaID;
        this.korisnikID = korisnikID;
        this.cenaPrevoza = cenaPrevoza;
    }

    public int getPrevozID() {
        return prevozID;
    }

    public int getBrojPutnika() {
        return brojPutnika;
    }

    public void setBrojPutnika(int brojPutnika) {
        this.brojPutnika = brojPutnika;
    }

    public LocalDate getDatumPolazak() {
        return datumPolazak;
    }

    public void setDatumPolazak(LocalDate datumPolazak) {
        this.datumPolazak = datumPolazak;
    }

    public LocalTime getVremePolazak() {
        return vremePolazak;
    }

    public void setVremePolazak(LocalTime vremePolazak) {
        this.vremePolazak = vremePolazak;
    }

    public int getPlanetaID() {
        return planetaID;
    }

    public void setPlanetaID(int planetaID) {
        this.planetaID = planetaID;
    }

    public int getKorisnikID() {
        return korisnikID;
    }

    public void setKorisnikID(int korisnikID) {
        this.korisnikID = korisnikID;
    }

    public int getCenaPrevoza() { return cenaPrevoza; }

    public void setCenaPrevoza(int cenaPrevoza) { this.cenaPrevoza = cenaPrevoza; }
}
