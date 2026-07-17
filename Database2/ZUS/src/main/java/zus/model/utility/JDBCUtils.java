package zus.model.utility;

import zus.model.*;
import zus.model.base.Server;
import zus.view.MainView;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Properties;

public class JDBCUtils {

    public static Connection connection = null;

    public static void connect() {
        Properties properties = new Properties();
        properties.put("user", "root");
        properties.put("password", "");
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/zus_baza", properties);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static List<Planet> selectAllFromPlanet() {
        List<Planet> planets = new ArrayList<>();
        String query = "select * from planetasatelit";
        try {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            while (resultSet.next()) {
                int planeta_id = resultSet.getInt(1);
                String naziv = resultSet.getString(2);
                boolean je_planeta = resultSet.getBoolean(3);
                int udaljenostZvezde = resultSet.getInt(4);
                int maxTemp = resultSet.getInt(5);
                int minTemp = resultSet.getInt(6);
                int kiseonik = resultSet.getInt(7);
                int gas = resultSet.getInt(8);
                int visinaGrav = resultSet.getInt(9);
                int brzinaOrb = resultSet.getInt(10);
                int letalnost = resultSet.getInt(11);
                boolean nastanjivo = resultSet.getBoolean(12);
                int cenaPuta = resultSet.getInt(13);
                Planet planeta = new Planet(planeta_id, naziv, je_planeta,udaljenostZvezde, maxTemp, minTemp, kiseonik, gas, visinaGrav, brzinaOrb, letalnost, nastanjivo, cenaPuta);
                planets.add(planeta);
            }
            JDBCUtils.updateMinTempForPlanets();
            JDBCUtils.updateMaxTempForPlanets();
            JDBCUtils.updateNastanjivo();
            JDBCUtils.spec1();
            JDBCUtils.spec2();
            spec3();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return planets;
    }

    public static List<Korisnik> selectAllFromKorisnik(){
        List<Korisnik> korisnici = new ArrayList<>();
        String query = "select * from korisnik";
        try {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            while (resultSet.next()) {
                int korisnik_id = resultSet.getInt(1);
                String ime = resultSet.getString(2);
                String prezime = resultSet.getString(3);
                String username = resultSet.getString(4);
                String lozinka = resultSet.getString(5);
                Korisnik korisnik = new Korisnik(korisnik_id, ime, prezime, username, lozinka);
                korisnici.add(korisnik);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return korisnici;
    }

    public static void insertIntoKorisnik(String ime, String prezime, String username, String lozinka) {
        String query = "insert into korisnik (ime, prezime, username, lozinka)" +
                "values (?, ?, ?, ?)";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            connection.setAutoCommit(false);
            statement.setString(1, ime);
            statement.setString(2, prezime);
            statement.setString(3, username);
            statement.setString(4, lozinka);
            statement.executeUpdate();
            connection.commit();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean checkKorisnikExists(String username, String lozinka) {
        String query = "SELECT COUNT(*) FROM korisnik WHERE username = ? AND lozinka = ?";
        String query1 = "SELECT korisnik_id FROM korisnik  WHERE username = ? AND lozinka = ? ";
        try {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, username);
            statement.setString(2, lozinka);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                int count = resultSet.getInt(1);

                PreparedStatement statement1 = connection.prepareStatement(query1);
                statement1.setString(1, username);
                statement1.setString(2, lozinka);
                ResultSet resultSet1 = statement1.executeQuery();
                if (resultSet1.next()) {
                    MainView.currentKorisnik = resultSet1.getInt("korisnik_id");
                }

                return count > 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return false;
    }

    public static List<Misija> selectAllFromMisija(){
        List<Misija> misije = new ArrayList<>();
        String query = "select * from misija";
        try {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);
            while (resultSet.next()) {
                int misija_id = resultSet.getInt(1);
                int temp = resultSet.getInt(2);
                int planeta_id = resultSet.getInt(3);
                Misija misija = new Misija(misija_id, temp, planeta_id);
                misije.add(misija);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return misije;
    }

    public static void updateMinTempForPlanets() {
        String minTempQuery = "SELECT planeta_id, MIN(temp) AS min_temp FROM misija GROUP BY planeta_id";
        String updateQuery = "UPDATE planetasatelit SET minTemp = ? WHERE planeta_id = ?";

        try {
            Statement minTempStatement = connection.createStatement();
            ResultSet minTempResultSet = minTempStatement.executeQuery(minTempQuery);

            PreparedStatement updateStatement = connection.prepareStatement(updateQuery);

            while (minTempResultSet.next()) {
                int planeta_id = minTempResultSet.getInt("planeta_id");
                int minTemp = minTempResultSet.getInt("min_temp");

                updateStatement.setInt(1, minTemp);
                updateStatement.setInt(2, planeta_id);
                updateStatement.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void updateMaxTempForPlanets() {
        String maxTempQuery = "SELECT planeta_id, MAX(temp) AS max_temp FROM misija GROUP BY planeta_id";
        String updateQuery = "UPDATE planetasatelit SET maxTemp = ? WHERE planeta_id = ?";

        try {
            Statement maxTempStatement = connection.createStatement();
            ResultSet maxTempResultSet = maxTempStatement.executeQuery(maxTempQuery);

            PreparedStatement updateStatement = connection.prepareStatement(updateQuery);

            while (maxTempResultSet.next()) {
                int planeta_id = maxTempResultSet.getInt("planeta_id");
                int maxTemp = maxTempResultSet.getInt("max_temp");

                updateStatement.setInt(1, maxTemp);
                updateStatement.setInt(2, planeta_id);
                updateStatement.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private static void updateNastanjivo() {
        String updateQuery = "UPDATE planetasatelit " +
                "SET nastanjivo = true " +
                "WHERE udaljenostZvezde BETWEEN 100 AND 200 " +
                "AND minTemp BETWEEN 150 AND 250 " +
                "AND maxTemp BETWEEN 250 AND 350 " +
                "AND kiseonik BETWEEN 15 AND 25 " +
                "AND (kiseonik + gas) BETWEEN 90 AND 99 " +
                "AND visinaGrav > 1000 " +
                "AND brzinaOrb BETWEEN 25 AND 35 " +
                "AND letalnost < 20";
        try {
            Statement statement = connection.createStatement();
            statement.executeUpdate(updateQuery);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static List<Prostor> selectAllFromProstor(int currentKorisnik) {
        List<Prostor> prostori = new ArrayList<>();
        String query = "SELECT * FROM prostor WHERE korisnikID = ?";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, currentKorisnik);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                int prostorID = resultSet.getInt(1);
                String tipProstora = resultSet.getString(2);
                boolean lift = resultSet.getBoolean(3);
                int kvadratura = resultSet.getInt(4);
                int cena = resultSet.getInt(5);
                int planetaID = resultSet.getInt(6);
                Prostor prostor = new Prostor(prostorID, tipProstora, lift, kvadratura, cena, planetaID, currentKorisnik);
                prostori.add(prostor);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return prostori;
    }

    public static List<Prevoz> selectAllFromPrevoz(int currentKorisnik) {
        List<Prevoz> prevozi = new ArrayList<>();
        String query = "SELECT * FROM prevoz WHERE korisnikID = ?";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, currentKorisnik);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                int prevozID = resultSet.getInt(1);
                int brojPutnika = resultSet.getInt(2);
                LocalDate datumPolazak = resultSet.getDate(3).toLocalDate();
                LocalTime vremePolazak = resultSet.getTime(4).toLocalTime();
                int planeta_id = resultSet.getInt(5);
                int cenaPrevoza = resultSet.getInt(7);
                Prevoz prevoz = new Prevoz(prevozID, brojPutnika, datumPolazak, vremePolazak, planeta_id, currentKorisnik, cenaPrevoza);
                prevozi.add(prevoz);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return prevozi;
    }

    public static List<Prostor> selectProstorByPlanetID(int planetId) {
        List<Prostor> prostori = new ArrayList<>();
        lol(planetId); // lol
        String query = "SELECT * FROM prostor WHERE planeta_id = ? AND korisnikID IS NULL";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, planetId);
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                int prostorID = resultSet.getInt(1);
                String tipProstora = resultSet.getString(2);
                boolean lift = resultSet.getBoolean(3);
                int kvadratura = resultSet.getInt(4);
                int cena = resultSet.getInt(5);
                int planetaID = resultSet.getInt(6);
                int korisnikID = resultSet.getInt(7);
                Prostor prostor = new Prostor(prostorID, tipProstora, lift, kvadratura, cena, planetaID, korisnikID);
                prostori.add(prostor);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return prostori;
    }

    public static void updateKorisnikId(int currentKorisnikId, int currentProstorId) {
        String updateQuery = "UPDATE prostor SET korisnikID = ? WHERE prostorID = ?";

        try {
            PreparedStatement pstmt = connection.prepareStatement(updateQuery);
            pstmt.setInt(1, currentKorisnikId);
            pstmt.setInt(2, currentProstorId);

            int rowsAffected = pstmt.executeUpdate();
            System.out.println("Rows affected: " + rowsAffected);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static List<String> getNazivList() {
        List<String> nazivList = new ArrayList<>();
        String query = "SELECT naziv FROM planetasatelit WHERE nastanjivo = true";
        try (Statement statement = connection.createStatement()) {
            ResultSet resultSet = statement.executeQuery(query);
            while (resultSet.next()) {
                String naziv = resultSet.getString("naziv");
                nazivList.add(naziv);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return nazivList;
    }

    public static void insertIntoPrevoz(int brojPutnika, LocalDate datumPolazak, LocalTime vremePolazak, String naziv, int currentKorisnik) {
        String query1 = "SELECT planeta_id FROM planetasatelit WHERE naziv = ?";
        String query2 = "INSERT INTO prevoz (brojPutnika, datumPolazak, vremePolazak, planeta_id, korisnikID) VALUES (?, ?, ?, ?, ?)";
        try {
            PreparedStatement statement1 = connection.prepareStatement(query1);
            statement1.setString(1, naziv);
            ResultSet resultSet = statement1.executeQuery();
            if (resultSet.next()) {
                int planetaID = resultSet.getInt("planeta_id");

                PreparedStatement statement2 = connection.prepareStatement(query2);
                connection.setAutoCommit(false);
                statement2.setInt(1, brojPutnika);
                statement2.setString(2, datumPolazak.getYear() + "-" + datumPolazak.getMonthValue() + "-" + datumPolazak.getDayOfMonth());
                statement2.setString(3, vremePolazak.getHour() + ":" + vremePolazak.getMinute());
                statement2.setInt(4, planetaID);
                statement2.setInt(5, currentKorisnik);
                statement2.executeUpdate();
                connection.commit();
            } else {
                throw new RuntimeException("Nema te planete");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static int getCenaPuta(String naziv) {
        String query = "SELECT cenaPuta FROM planetasatelit WHERE naziv = ?";
        int cenaPuta = -1; // Default value in case no result is found

        try {
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, naziv);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                cenaPuta = resultSet.getInt("cenaPuta");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return cenaPuta;
    }

    public static void updateCenaPrevozaBasedOnPlaneta() {
        String selectQuery = "SELECT planeta_id, cenaPuta FROM planetasatelit";
        String updateQuery = "UPDATE prevoz SET cenaPrevoza = ? WHERE planeta_id = ?";

        try {
            Statement selectStatement = connection.createStatement();
            ResultSet resultSet = selectStatement.executeQuery(selectQuery);

            PreparedStatement updateStatement = connection.prepareStatement(updateQuery);

            while (resultSet.next()) {
                int planetaId = resultSet.getInt("planeta_id");
                int cenaPuta = resultSet.getInt("cenaPuta");

                updateStatement.setInt(1, cenaPuta);
                updateStatement.setInt(2, planetaId);
                updateStatement.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void spec1() {
        String query = "SELECT AVG(gas) AS avgGas FROM planetasatelit WHERE je_planeta = false AND nastanjivo = true";
        double averageGas = -1;

        try {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);

            if (resultSet.next()) {
                averageGas = resultSet.getDouble("avgGas");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Prosecan procenat gasa u atmosferi nastanjivih satelita: " + averageGas);
    }

    public static void spec2() {
        String query = "SELECT prostorID " +
                "FROM prostor " +
                "WHERE lift = true " +
                "ORDER BY kvadratura / cena DESC " +
                "LIMIT 1";

        int id = -1;

        try {
            PreparedStatement statement = connection.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                id = resultSet.getInt(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        System.out.println("ID prostora sa najboljim odnosom cene i kvaliteta: " + id);
    }

    public static void spec3() {
        String query = "SELECT AVG(ASCII(SUBSTRING(ime, LENGTH(ime) - 1, 1))) " +
                "AS avg_ascii_value " +
                "FROM korisnik";

        int avg = -1;

        try {
            PreparedStatement statement = connection.prepareStatement(query);
            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                avg = resultSet.getInt(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Prosecno pretposlednje slovo u korisnickim imenima svih korisnika: " + (char)avg);
    }

    public static void lol(int p){
        System.out.println("Hej"+p);
    }

    private JDBCUtils() {

    }


}
