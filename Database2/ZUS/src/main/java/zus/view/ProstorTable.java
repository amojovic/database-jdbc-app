package zus.view;

import javafx.collections.FXCollections;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import zus.model.Planet;
import zus.model.Prostor;

import java.util.List;

public class ProstorTable extends TableView<Prostor> {
    public ProstorTable(List<Prostor> values) {
        super(FXCollections.observableArrayList(values));

        TableColumn<Prostor, Integer> tcProstorID = new TableColumn<>("ProstorID");
        TableColumn<Prostor, String> tcTipProstora = new TableColumn<>("TipProstora");
        TableColumn<Prostor, Boolean> tcLift = new TableColumn<>("Lift");
        TableColumn<Prostor, Integer> tcKvadratura = new TableColumn<>("Kvadratura");
        TableColumn<Prostor, Integer> tcCena = new TableColumn<>("Cena");
        TableColumn<Prostor, Integer> tcPlanetaID = new TableColumn<>("PlanetaID");
        TableColumn<Prostor, Integer> tcKorisnikID = new TableColumn<>("KorisnikID");


        tcProstorID.setCellValueFactory(new PropertyValueFactory<>("ProstorID"));
        tcTipProstora.setCellValueFactory(new PropertyValueFactory<>("TipProstora"));
        tcLift.setCellValueFactory(new PropertyValueFactory<>("Lift"));
        tcKvadratura.setCellValueFactory(new PropertyValueFactory<>("Kvadratura"));
        tcCena.setCellValueFactory(new PropertyValueFactory<>("Cena"));
        tcPlanetaID.setCellValueFactory(new PropertyValueFactory<>("PlanetaID"));
        tcKorisnikID.setCellValueFactory(new PropertyValueFactory<>("KorisnikID"));

        super.getColumns().add(tcProstorID);
        super.getColumns().add(tcTipProstora);
        super.getColumns().add(tcLift);
        super.getColumns().add(tcKvadratura);
        super.getColumns().add(tcCena);
        super.getColumns().add(tcPlanetaID);
        super.getColumns().add(tcKorisnikID);
    }
}
