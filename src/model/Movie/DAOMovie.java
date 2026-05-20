package model.Movie;

import model.Connector;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DAOMovie implements InterfaceDAOMovie {

    @Override
    public void insert(ModelMovie movie) {
        try (Connection conn = Connector.connect()) {
            String query = "INSERT INTO film (judul, alur, penokohan, akting, nilai) VALUES (?, ?, ?, ?, ?);";
            PreparedStatement statement = conn.prepareStatement(query);
            statement.setString(1, movie.getJudul());
            statement.setFloat(2, movie.getAlur());
            statement.setFloat(3, movie.getPenokohan());
            statement.setFloat(4, movie.getAkting());
            statement.setFloat(5, movie.getNilai());
            statement.executeUpdate();
        } catch (SQLException | ClassNotFoundException e) {
            System.out.println("Input failed : " + e.getLocalizedMessage());
        }
    }

    @Override
    public void update(ModelMovie movie) {
        try (Connection conn = Connector.connect()) {
            String query = "UPDATE film SET judul=?, alur=?, penokohan=?, akting=?, nilai=? WHERE id_film=?;";
            PreparedStatement statement = conn.prepareStatement(query);
            statement.setString(1, movie.getJudul());
            statement.setFloat(2, movie.getAlur());
            statement.setFloat(3, movie.getPenokohan());
            statement.setFloat(4, movie.getAkting());
            statement.setFloat(5, movie.getNilai());
            statement.setInt(6, movie.getIdFilm());
            statement.executeUpdate();
        } catch (SQLException | ClassNotFoundException e) {
            System.out.println("Update failed: " + e.getLocalizedMessage());
        }
    }

    @Override
    public void delete(int id) {
        try (Connection conn = Connector.connect()) {
            String query = "DELETE FROM film WHERE id_film=?;";
            PreparedStatement statement = conn.prepareStatement(query);
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException | ClassNotFoundException e) {
            System.out.println("Delete failed: " + e.getLocalizedMessage());
        }
    }

    @Override
    public List<ModelMovie> getAll() {
        List<ModelMovie> listMovie = new ArrayList<>();
        try (Connection conn = Connector.connect()) {
            Statement statement = conn.createStatement();
            String query = "SELECT * FROM film;";
            ResultSet resultSet = statement.executeQuery(query);
            while (resultSet.next()) {
                ModelMovie movie = new ModelMovie();
                movie.setIdFilm(resultSet.getInt("id_film"));
                movie.setJudul(resultSet.getString("judul"));
                movie.setAlur(resultSet.getFloat("alur"));
                movie.setPenokohan(resultSet.getFloat("penokohan"));
                movie.setAkting(resultSet.getFloat("akting"));
                movie.setNilai(resultSet.getFloat("nilai"));
                listMovie.add(movie);
            }
        } catch (SQLException | ClassNotFoundException e) {
            System.out.println("Error : " + e.getLocalizedMessage());
        }
        return listMovie;
    }
}
