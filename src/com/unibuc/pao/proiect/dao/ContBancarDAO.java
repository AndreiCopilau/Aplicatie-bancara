package com.unibuc.pao.proiect.dao;

import com.unibuc.pao.proiect.ContBancar;
import com.unibuc.pao.proiect.Clienti;

import java.sql.*;

public class ContBancarDAO {
    private static ContBancarDAO instance = null;
    private Connection connection;

    private ContBancarDAO() {
        try {
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/proiect_banca", "root", "andreisql7");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static ContBancarDAO getInstance() {
        if (instance == null) {
            instance = new ContBancarDAO();
        }
        return instance;
    }

    // CREATE
    public void createCont(int clientId, ContBancar cont) {
        try {
            String sql = "INSERT INTO conturi_bancare (id_client, iban, sold) VALUES (?, ?, ?)";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, clientId);
            stmt.setString(2, cont.getIban());
            stmt.setDouble(3, cont.getSold());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // READ
    public ContBancar getContByClientId(int clientId) {
        try {
            String sql = "SELECT * FROM conturi_bancare WHERE id_client = ?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, clientId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                int idClient = rs.getInt("id_client");
                Clienti titular = ClientDAO.getInstance().getClientById(idClient);

                return new ContBancar(
                        titular,
                        rs.getString("iban"),
                        rs.getDouble("sold")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }


    // UPDATE - de exemplu update sold
    public void updateSold(int clientId, double newSold) {
        try {
            String sql = "UPDATE conturi_bancare SET sold = ? WHERE id_client = ?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setDouble(1, newSold);
            stmt.setInt(2, clientId);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void deleteCont(int clientId) {
        try {
            String sql = "DELETE FROM conturi_bancare WHERE id_client = ?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, clientId);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public int getContIdByClientId(int clientId) {
        try {
            String sql = "SELECT id FROM conturi_bancare WHERE id_client = ?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, clientId);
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
