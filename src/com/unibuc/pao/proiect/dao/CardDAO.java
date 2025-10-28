package com.unibuc.pao.proiect.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CardDAO {
    private static CardDAO instance = null;
    private Connection connection;

    private CardDAO() {
        try {
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/proiect_banca", "root", "andreisql7");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static CardDAO getInstance() {
        if (instance == null) {
            instance = new CardDAO();
        }
        return instance;
    }

    // CREATE
    public void createCard(int clientId, String tip, String numar, String dataExp, double limitaCredit, double soldCredit, Integer idCont) {
        try {
            String sql = "INSERT INTO carduri (id_client, tip, numar_card, data_expirare, limita_credit, sold_credit, id_cont) VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, clientId);
            stmt.setString(2, tip);
            stmt.setString(3, numar);
            stmt.setString(4, dataExp);
            stmt.setDouble(5, limitaCredit);
            stmt.setDouble(6, soldCredit);
            if (idCont != null)
                stmt.setInt(7, idCont);
            else
                stmt.setNull(7, Types.INTEGER);

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // READ - toate cardurile clientului
    public List<String> getCarduriByClientId(int clientId) {
        List<String> carduri = new ArrayList<>();
        try {
            String sql = "SELECT * FROM carduri WHERE id_client = ?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, clientId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                String card = rs.getString("tip") + " - " + rs.getString("numar_card") + " - Exp: " + rs.getString("data_expirare");
                carduri.add(card);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return carduri;
    }

    // UPDATE - de exemplu update sold credit
    public void updateSoldCredit(int clientId, double newSoldCredit) {
        try {
            String sql = "UPDATE carduri SET sold_credit = ? WHERE id_client = ? AND tip = 'credit'";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setDouble(1, newSoldCredit);
            stmt.setInt(2, clientId);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE - sterge toate cardurile clientului
    public void deleteCarduriByClientId(int clientId) {
        try {
            String sql = "DELETE FROM carduri WHERE id_client = ?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, clientId);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
