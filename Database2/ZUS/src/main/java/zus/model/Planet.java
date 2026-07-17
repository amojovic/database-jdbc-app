package zus.model;

import java.time.LocalDate;

public class Planet {

    private final int planetaID;

    private String naziv;

    private boolean jePlaneta;
    private int udaljenostZvezde;

    private int maxTemp;
    private int minTemp;
    private int kiseonik;
    private int gas;
    private int visinaGrav;
    private int brzinaOrb;
    private int letalnost;
    private boolean nastanjivo;
    private int cenaPuta;

    public Planet(int planetaID, String naziv, boolean jePlaneta,int udaljenostZvezde, int maxTemp, int minTemp, int kiseonik, int gas, int visinaGrav, int brzinaOrb, int letalnost, boolean nastanjivo, int cenaPuta) {
        this.planetaID = planetaID;
        this.naziv = naziv;
        this.jePlaneta = jePlaneta;
        this.udaljenostZvezde = udaljenostZvezde;
        this.maxTemp = maxTemp;
        this.minTemp = minTemp;
        this.kiseonik = kiseonik;
        this.gas = gas;
        this.visinaGrav = visinaGrav;
        this.brzinaOrb = brzinaOrb;
        this.letalnost = letalnost;
        this.nastanjivo = nastanjivo;
        this.cenaPuta = cenaPuta;
    }


    public int getPlanetaID() {
        return planetaID;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public boolean isJePlaneta() {
        return jePlaneta;
    }

    public void setJePlaneta(boolean jePlaneta) {
        this.jePlaneta = jePlaneta;
    }

    public int getMaxTemp() {
        return maxTemp;
    }

    public void setMaxTemp(int maxTemp) {
        this.maxTemp = maxTemp;
    }

    public int getMinTemp() {
        return minTemp;
    }

    public void setMinTemp(int minTemp) {
        this.minTemp = minTemp;
    }

    public int getKiseonik() {
        return kiseonik;
    }

    public void setKiseonik(int kiseonik) {
        this.kiseonik = kiseonik;
    }

    public int getGas() {
        return gas;
    }

    public void setGas(int gas) {
        this.gas = gas;
    }

    public int getVisinaGrav() {
        return visinaGrav;
    }

    public void setVisinaGrav(int visinaGrav) {
        this.visinaGrav = visinaGrav;
    }

    public int getBrzinaOrb() {
        return brzinaOrb;
    }

    public void setBrzinaOrb(int brzinaOrb) {
        this.brzinaOrb = brzinaOrb;
    }

    public int getLetalnost() {
        return letalnost;
    }

    public void setLetalnost(int letalnost) {
        this.letalnost = letalnost;
    }

    public boolean isNastanjivo() {
        return nastanjivo;
    }

    public void setNastanjivo(boolean nastanjivo) {
        this.nastanjivo = nastanjivo;
    }

    public int getUdaljenostZvezde() {
        return udaljenostZvezde;
    }

    public void setUdaljenostZvezde(int udaljenostZvezde) {
        this.udaljenostZvezde = udaljenostZvezde;
    }
    public int getCenaPuta() {
        return cenaPuta;
    }
}