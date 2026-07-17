package zus.view;

import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import zus.model.Korisnik;
import zus.model.Planet;
import zus.model.Prevoz;
import zus.model.Prostor;
import zus.model.base.Server;
import zus.model.utility.JDBCUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

public class MainView extends Stage {
    private final TableView<Planet> tvPlanete = new PlanetTable(Server.SERVER.getPlanete());
    private final TableView<Prostor> tvProstor = new ProstorTable(Server.SERVER.getProstori());

    public static int selectedPlanetId;
    public static int selectedProstorId;

    public static int currentKorisnik;

    private static int brojPutnikaInt;


    public MainView() {
        setTitle("ZUS");

        GridPane registrationForm = new GridPane();
        registrationForm.setPadding(new Insets(10));
        registrationForm.setVgap(10);
        registrationForm.setHgap(10);

        Label imeLabel = new Label("Ime:");
        TextField imeField = new TextField();

        Label prezimeLabel = new Label("Prezime:");
        TextField prezimeField = new TextField();

        Label usernameRegLabel = new Label("Username:");
        TextField usernameRegField = new TextField();

        Label lozinkaRegLabel = new Label("Lozinka:");
        PasswordField lozinkaRegField = new PasswordField();

        Button registerButton = new Button("Register");

        Label obavestenje = new Label("");

        registrationForm.add(imeLabel, 0, 0);
        registrationForm.add(imeField, 1, 0);
        registrationForm.add(prezimeLabel, 0, 1);
        registrationForm.add(prezimeField, 1, 1);
        registrationForm.add(usernameRegLabel, 0, 2);
        registrationForm.add(usernameRegField, 1, 2);
        registrationForm.add(lozinkaRegLabel, 0, 3);
        registrationForm.add(lozinkaRegField, 1, 3);
        registrationForm.add(registerButton, 1, 4);

        registerButton.setOnAction(e -> {
            String ime = imeField.getText();
            String prezime = prezimeField.getText();
            String username = usernameRegField.getText();
            String lozinka = lozinkaRegField.getText();

            JDBCUtils.insertIntoKorisnik(ime, prezime, username, lozinka);
            List<Korisnik> korisnici = JDBCUtils.selectAllFromKorisnik();
            Server.SERVER.setKorisnici(korisnici);
            imeField.clear();
            prezimeField.clear();
            usernameRegField.clear();
            lozinkaRegField.clear();

        });

        GridPane loginForm = new GridPane();
        loginForm.setPadding(new Insets(10));
        loginForm.setVgap(10);
        loginForm.setHgap(10);

        Label usernameLoginLabel = new Label("Username:");
        TextField usernameLoginField = new TextField();

        Label lozinkaLoginLabel = new Label("Lozinka:");
        PasswordField lozinkaLoginField = new PasswordField();

        Button loginButton = new Button("Login");

        loginForm.add(usernameLoginLabel, 0, 0);
        loginForm.add(usernameLoginField, 1, 0);
        loginForm.add(lozinkaLoginLabel, 0, 1);
        loginForm.add(lozinkaLoginField, 1, 1);
        loginForm.add(loginButton, 1, 2);
        loginForm.add(obavestenje, 1, 3);

        loginButton.setOnAction(e -> {
            String username = usernameLoginField.getText();
            String lozinka = lozinkaLoginField.getText();
            if(JDBCUtils.checkKorisnikExists(username,lozinka) == true){
                System.out.println("Korisnik: "+currentKorisnik);
                usernameLoginField.clear();
                lozinkaLoginField.clear();
                obavestenje.setText("");
                openNewWindow();
            }
            else{
                obavestenje.setText("Lose ste uneli podatke.");
            }
        });

        // Main container
        HBox mainLayout = new HBox(20);
        mainLayout.setPadding(new Insets(10));
        mainLayout.getChildren().addAll(registrationForm, loginForm);

        Scene scene = new Scene(mainLayout, 600, 300);
        this.setScene(scene);
        this.show();
    }

    private void openNewWindow() {
        Stage newStage = new Stage();
        newStage.setTitle("Planete i sateliti");

        Button btnProstor = new Button("Prostor");
        Button btnPrevoz = new Button("Prevoz");
        Button btnPregled = new Button("Pregled");

        btnProstor.setOnAction(e -> openProstorWindow());
        btnPrevoz.setOnAction(e -> openPrevozWindow());
        btnPregled.setOnAction(e -> openPregledWindow());

        VBox buttonBox = new VBox(10);
        buttonBox.getChildren().addAll(btnProstor, btnPrevoz, btnPregled);

        HBox root = new HBox(10);

        tvPlanete.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
        tvPlanete.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                selectedPlanetId =  newSelection.getPlanetaID();
                System.out.println(selectedPlanetId);
            }
        });
        root.getChildren().addAll(tvPlanete, buttonBox);

        Scene newScene = new Scene(root, 1200, 500);

        newStage.setScene(newScene);
        newStage.show();
    }

    private Stage currentProstorWindow = null;

    private void openProstorWindow() {
        if (currentProstorWindow != null) {
            currentProstorWindow.close();
        }

        tvProstor.getItems().clear();
        List<Prostor> prostori = JDBCUtils.selectProstorByPlanetID(selectedPlanetId);
        Server.SERVER.setProstori(prostori);
        tvProstor.getItems().addAll(prostori);

        tvProstor.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
        tvProstor.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                selectedProstorId =  newSelection.getProstorID();
                System.out.println("Prostor"+selectedProstorId);
            }
        });

        Stage stage = new Stage();
        stage.setTitle("Prostor");

        Button btnKupi = new Button("Kupi");
        btnKupi.setOnAction(event -> {
            JDBCUtils.updateKorisnikId(currentKorisnik,selectedProstorId);
        });

        HBox hbox = new HBox();
        hbox.setSpacing(10);

        hbox.getChildren().addAll(tvProstor, btnKupi);

        Scene scene = new Scene(hbox, 800, 400);
        stage.setScene(scene);

        currentProstorWindow = stage;

        stage.show();
    }

    private void openPrevozWindow() {
        Stage stage = new Stage();
        stage.setTitle("Prevoz");

        Label brojPutnikaLabel = new Label("Broj putnika:");
        TextField brojPutnikaField = new TextField();

        Label datumLabel = new Label("Datum polaska:");
        DatePicker datumPicker = new DatePicker();

        Label vremeLabel = new Label("Vreme polaska:");
        TextField vremeField = new TextField();
        vremeField.setPromptText("HH:MM");

        Label nazivLabel = new Label("Destinacija:");
        ComboBox<String> nazivComboBox = new ComboBox<>();
        nazivComboBox.getItems().addAll(JDBCUtils.getNazivList());

        Label cenaLabel= new Label();
        cenaLabel.setText("Cena karte: ");
        nazivComboBox.getSelectionModel().selectedItemProperty().addListener((options, oldValue, newValue) -> {
            if (newValue != null) {
                cenaLabel.setText("Cena Karte: " + JDBCUtils.getCenaPuta(newValue) + "€");
            }
        });

        Label errorLabel = new Label();
        errorLabel.setStyle("-fx-text-fill: red;");

        Button submitButton = new Button("Submit");
        submitButton.setOnAction(event -> {
            String brojPutnika = brojPutnikaField.getText();
            LocalDate datumPolazak = datumPicker.getValue();
            String vremeString = vremeField.getText();
            LocalTime vremePolazak = null;
            String naziv = nazivComboBox.getValue();

            if (brojPutnika.isEmpty() || datumPolazak == null || vremeString.isEmpty() || naziv == null) {
                errorLabel.setText("All fields must be filled!");
                return;
            }

            try {
                brojPutnikaInt = Integer.parseInt(brojPutnika);
                vremePolazak = LocalTime.parse(vremeString, DateTimeFormatter.ofPattern("HH:mm"));
            } catch (NumberFormatException e) {
                errorLabel.setText("Broj putnika must be an integer!");
                return;
            } catch (DateTimeParseException e) {
                errorLabel.setText("Invalid time format! Use HH:MM.");
                return;
            }

            try {
                JDBCUtils.insertIntoPrevoz(brojPutnikaInt, datumPolazak, vremePolazak, naziv, currentKorisnik);

                brojPutnikaField.clear();
                datumPicker.setValue(null);
                vremeField.clear();
                nazivComboBox.getSelectionModel().clearSelection();
                errorLabel.setText("");
            } catch (RuntimeException e) {
                errorLabel.setText("An error occurred while inserting into the database.");
            }
        });

        VBox vbox = new VBox(10, brojPutnikaLabel, brojPutnikaField, datumLabel, datumPicker, vremeLabel, vremeField, nazivLabel, nazivComboBox, cenaLabel, errorLabel, submitButton);
        vbox.setPadding(new javafx.geometry.Insets(10));

        Scene scene = new Scene(vbox, 300, 360);
        stage.setScene(scene);
        stage.show();
    }

    private void openPregledWindow() {
        Stage stage = new Stage();
        stage.setTitle("Pregled");
        JDBCUtils.updateCenaPrevozaBasedOnPlaneta();

        TableView<Prostor> tvPregled1 = new ProstorTable(Server.SERVER.getProstori());
        TableView<Prevoz> tvPregled2 = new PrevozTable(Server.SERVER.getPrevozi());

        tvPregled1.getItems().clear();
        List<Prostor> prostori = JDBCUtils.selectAllFromProstor(currentKorisnik);
        tvPregled1.getItems().addAll(prostori);

        tvPregled2.getItems().clear();
        List<Prevoz> prevozi = JDBCUtils.selectAllFromPrevoz(currentKorisnik);
        tvPregled2.getItems().addAll(prevozi);

        HBox hbox = new HBox(tvPregled1, tvPregled2);
        Scene scene = new Scene(hbox, 1400, 400);
        stage.setScene(scene);
        stage.show();
    }
}

