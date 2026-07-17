package zus.view;

import javafx.collections.FXCollections;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import zus.model.Prevoz;
import zus.model.Prostor;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class PrevozTable extends TableView<Prevoz> {
    public PrevozTable(List<Prevoz> values) {
        super(FXCollections.observableArrayList(values));

        TableColumn<Prevoz, Integer> tcPrevozID = new TableColumn<>("PrevozID");
        TableColumn<Prevoz, Integer> tcBrojPutnika = new TableColumn<>("BrojPutnika");
        TableColumn<Prevoz, LocalDate> tcDatumPolazak = new TableColumn<>("DatumPolazak");
        TableColumn<Prevoz, LocalTime> tcVremePolazak = new TableColumn<>("VremePolazak");
        TableColumn<Prevoz, Integer> tcPlanetaID = new TableColumn<>("PlanetaID");
        TableColumn<Prevoz, Integer> tcKorisnikID = new TableColumn<>("KorisnikID");
        TableColumn<Prevoz, Integer> tcCenaPrevoza = new TableColumn<>("CenaPrevoza");

        tcPrevozID.setCellValueFactory(new PropertyValueFactory<>("PrevozID"));
        tcBrojPutnika.setCellValueFactory(new PropertyValueFactory<>("BrojPutnika"));
        tcDatumPolazak.setCellValueFactory(new PropertyValueFactory<>("DatumPolazak"));
        tcVremePolazak.setCellValueFactory(new PropertyValueFactory<>("VremePolazak"));
        tcPlanetaID.setCellValueFactory(new PropertyValueFactory<>("PlanetaID"));
        tcKorisnikID.setCellValueFactory(new PropertyValueFactory<>("KorisnikID"));
        tcCenaPrevoza.setCellValueFactory(new PropertyValueFactory<>("CenaPrevoza"));

        super.getColumns().add(tcPrevozID);
        super.getColumns().add(tcBrojPutnika);
        super.getColumns().add(tcDatumPolazak);
        super.getColumns().add(tcVremePolazak);
        super.getColumns().add(tcPlanetaID);
        super.getColumns().add(tcKorisnikID);
        super.getColumns().add(tcCenaPrevoza);
    }
}
