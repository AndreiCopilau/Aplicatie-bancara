package com.unibuc.pao.proiect.dao;

import com.unibuc.pao.proiect.Clienti;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClientDAO {
    private static ClientDAO instance = null;
    private Connection connection;

    private ClientDAO() {
        try {
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/proiect_banca", "root", "andreisql7");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Pentru singleton
    public static ClientDAO getInstance() {
        if (instance == null) {
            instance = new ClientDAO();
        }
        return instance;
    }

    // CREATE
    public void createClient(Clienti client) {
        try {
            String sql = "INSERT INTO clienti (nume, cnp, adresa, telefon, email, parola) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, client.getNume());
            stmt.setString(2, client.getCnp());
            stmt.setString(3, client.getAdresa());
            stmt.setString(4, client.getTelefon());
            stmt.setString(5, client.getEmail());
            stmt.setString(6, client.getParola());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // READ
    public Clienti getClientById(int id) {
        try {
            String sql = "SELECT * FROM clienti WHERE id = ?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Clienti(
                        rs.getString("nume"),
                        rs.getString("cnp"),
                        rs.getString("adresa"),
                        rs.getString("telefon"),
                        rs.getString("email"),
                        rs.getString("parola")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // READ ALL
    public List<Clienti> getAllClients() {
        List<Clienti> clienti = new ArrayList<>();
        try {
            String sql = "SELECT * FROM clienti";
            PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Clienti c = new Clienti(
                        rs.getString("nume"),
                        rs.getString("cnp"),
                        rs.getString("adresa"),
                        rs.getString("telefon"),
                        rs.getString("email"),
                        rs.getString("parola")
                );
                clienti.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return clienti;
    }

    // UPDATE
    public void updateClient(int id, String nouaAdresa, String nouEmail) {
        try {
            String sql = "UPDATE clienti SET adresa = ?, email = ? WHERE id = ?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, nouaAdresa);
            stmt.setString(2, nouEmail);
            stmt.setInt(3, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void deleteClient(int id) {
        try {
            String sql = "DELETE FROM clienti WHERE id = ?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public int getClientIdByCnp(String cnp) {
        try {
            String sql = "SELECT id FROM clienti WHERE cnp = ?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, cnp);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("id");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

}
