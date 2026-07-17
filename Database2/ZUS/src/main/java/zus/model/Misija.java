package zus.model;

public class Misija {
    private final int misijaID;

    private int temp;
    private int planetaID;

    public Misija(int misijaID, int temp, int planetaID) {
        this.misijaID = misijaID;
        this.temp = temp;
        this.planetaID = planetaID;
    }

    public int getMisijaID() {
        return misijaID;
    }

    public int getTemp() {
        return temp;
    }

    public void setTemp(int temp) {
        this.temp = temp;
    }

    public int getPlanetaID() {
        return planetaID;
    }

    public void setPlanetaID(int planetaID) {
        this.planetaID = planetaID;
    }
}
