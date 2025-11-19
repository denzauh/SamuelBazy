package dao;

import db.DBConnection;
import model.Ksiazka;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class KsiazkaDAO {

    public void add(Ksiazka k) throws SQLException {
        String sql = "INSERT INTO ksiazki (tytul, autor, rok_wydania) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, k.getTytul());
            ps.setString(2, k.getAutor());
            ps.setInt(3, k.getRokWydania());
            ps.executeUpdate();
        }
    }

    public void update(Ksiazka k) throws SQLException {
        String sql = "UPDATE ksiazki SET tytul = ?, autor = ?, rok_wydania = ? WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, k.getTytul());
            ps.setString(2, k.getAutor());
            ps.setInt(3, k.getRokWydania());
            ps.setInt(4, k.getId());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM ksiazki WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public List<Ksiazka> getAll() throws SQLException {
        String sql = "SELECT * FROM ksiazki";
        List<Ksiazka> lista = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(new Ksiazka(
                        rs.getInt("id"),
                        rs.getString("tytul"),
                        rs.getString("autor"),
                        rs.getInt("rok_wydania")
                ));
            }
        }
        return lista;
    }
}
