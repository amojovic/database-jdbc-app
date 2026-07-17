package zus.model;

public class Prostor {
    private final int prostorID;

    private String tipProstora;
    private boolean lift;
    private int kvadratura;
    private int cena;
    private int planetaID;
    private int korisnikID;

    public Prostor(int prostorID, String tipProstora, boolean lift, int kvadratura, int cena, int planetaID, int korisnikID) {
        this.prostorID = prostorID;
        this.tipProstora = tipProstora;
        this.lift = lift;
        this.kvadratura = kvadratura;
        this.cena = cena;
        this.planetaID = planetaID;
        this.korisnikID = korisnikID;
    }

    public int getProstorID() {
        return prostorID;
    }

    public String getTipProstora() {
        return tipProstora;
    }

    public void setTipProstora(String tipProstora) {
        this.tipProstora = tipProstora;
    }

    public boolean isLift() {
        return lift;
    }

    public void setLift(boolean lift) {
        this.lift = lift;
    }

    public int getKvadratura() {
        return kvadratura;
    }

    public void setKvadratura(int kvadratura) {
        this.kvadratura = kvadratura;
    }

    public int getCena() {
        return cena;
    }

    public void setCena(int cena) {
        this.cena = cena;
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
}
