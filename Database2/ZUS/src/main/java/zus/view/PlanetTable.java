package zus.view;

import javafx.collections.FXCollections;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import zus.model.Planet;

import javax.security.auth.callback.Callback;
import java.util.List;

public class PlanetTable extends TableView<Planet> {
    public PlanetTable(List<Planet> values) {
        super(FXCollections.observableArrayList(values));

        TableColumn<Planet, Integer> tcPlanetId = new TableColumn<>("PlanetaID");
        TableColumn<Planet, String> tcNaziv = new TableColumn<>("Naziv");
        TableColumn<Planet, Boolean> tcJePlaneta = new TableColumn<>("JePlaneta");
        TableColumn<Planet, Integer> tcUdaljenostZvezde = new TableColumn<>("UdaljenostZvezde");
        TableColumn<Planet, Integer> tcMaxTemp = new TableColumn<>("MaxTemp");
        TableColumn<Planet, Integer> tcMinTemp = new TableColumn<>("MinTemp");
        TableColumn<Planet, Integer> tcKiseonik = new TableColumn<>("Kiseonik");
        TableColumn<Planet, Integer> tcGas = new TableColumn<>("Gas");
        TableColumn<Planet, Integer> tcVisinaGrav = new TableColumn<>("VisinaGrav");
        TableColumn<Planet, Integer> tcBrzinaOrb = new TableColumn<>("BrzinaOrb");
        TableColumn<Planet, Integer> tcLetalnost = new TableColumn<>("Letalnost");
        TableColumn<Planet, Boolean> tcNastanjivo = new TableColumn<>("Nastanjivo");
        TableColumn<Planet, Integer> tcCenaPuta = new TableColumn<>("Cena puta");

        tcPlanetId.setCellValueFactory(new PropertyValueFactory<>("PlanetaID"));
        tcNaziv.setCellValueFactory(new PropertyValueFactory<>("Naziv"));
        tcJePlaneta.setCellValueFactory(new PropertyValueFactory<>("JePlaneta"));
        tcUdaljenostZvezde.setCellValueFactory(new PropertyValueFactory<>("UdaljenostZvezde"));
        tcMaxTemp.setCellValueFactory(new PropertyValueFactory<>("MaxTemp"));
        tcMinTemp.setCellValueFactory(new PropertyValueFactory<>("MinTemp"));
        tcKiseonik.setCellValueFactory(new PropertyValueFactory<>("Kiseonik"));
        tcGas.setCellValueFactory(new PropertyValueFactory<>("Gas"));
        tcVisinaGrav.setCellValueFactory(new PropertyValueFactory<>("VisinaGrav"));
        tcBrzinaOrb.setCellValueFactory(new PropertyValueFactory<>("BrzinaOrb"));
        tcLetalnost.setCellValueFactory(new PropertyValueFactory<>("Letalnost"));
        tcNastanjivo.setCellValueFactory(new PropertyValueFactory<>("Nastanjivo"));
        tcCenaPuta.setCellValueFactory(new PropertyValueFactory<>("CenaPuta"));

        super.getColumns().add(tcPlanetId);
        super.getColumns().add(tcNaziv);
        super.getColumns().add(tcJePlaneta);
        super.getColumns().add(tcUdaljenostZvezde);
        super.getColumns().add(tcMaxTemp);
        super.getColumns().add(tcMinTemp);
        super.getColumns().add(tcKiseonik);
        super.getColumns().add(tcGas);
        super.getColumns().add(tcVisinaGrav);
        super.getColumns().add(tcBrzinaOrb);
        super.getColumns().add(tcLetalnost);
        super.getColumns().add(tcNastanjivo);
        super.getColumns().add(tcCenaPuta);
    }
}
