package zus.model.base;

import zus.model.*;
import zus.model.utility.JDBCUtils;
import zus.view.MainView;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Server {

    public static final Server SERVER = new Server();
    private final List<Planet> planete = new ArrayList<>();
    private final List<Korisnik> korisnici = new ArrayList<>();
    private final List<Misija> misije = new ArrayList<>();
    private final List<Prostor> prostori = new ArrayList<>();
    private final List<Prevoz> prevozi = new ArrayList<>();



    private Server() {
        this.setPlanete(JDBCUtils.selectAllFromPlanet());
        //this.setKorisnici(JDBCUtils.selectAllFromKorisnik());
        //this.setMisije(JDBCUtils.selectAllFromMisija());
        //this.setProstori(JDBCUtils.selectProstorByPlanetID(MainView.selectedPlanetId));
        //this.setProstori(JDBCUtils.selectAllFromProstor());
    }

    public List<Planet> getPlanete() {
        return planete;
    }


    public void setPlanete(Collection<Planet> planete) {
        this.planete.clear();
        this.planete.addAll(planete);
    }

    public List<Korisnik> getKorisnici() {
        return korisnici;
    }

    public void setKorisnici(Collection<Korisnik> korisnici){
        this.korisnici.clear();
        this.korisnici.addAll(korisnici);
    }

    public List<Misija> getMisije() {
        return misije;
    }

    public void setMisije(Collection<Misija> misije){
        this.misije.clear();
        this.misije.addAll(misije);
    }

    public List<Prostor> getProstori() {
        return prostori;
    }
    public void setProstori(Collection<Prostor> prostori){
        this.prostori.clear();
        this.prostori.addAll(prostori);
    }

    public List<Prevoz> getPrevozi() {
        return prevozi;
    }
    public void setPrevozi(Collection<Prevoz> prevozi){
        this.prevozi.clear();
        this.prevozi.addAll(prevozi);
    }
}
