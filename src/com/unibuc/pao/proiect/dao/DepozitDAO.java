package com.unibuc.pao.proiect.dao;

import com.unibuc.pao.proiect.Depozit;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DepozitDAO {
    private static DepozitDAO instance = null;
    private Connection connection;

    private DepozitDAO() {
        try {
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/proiect_banca", "root", "andreisql7");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static DepozitDAO getInstance() {
        if (instance == null) {
            instance = new DepozitDAO();
        }
        return instance;
    }

    // CREATE
    public void createDepozit(int clientId, Depozit depozit) {
        try {
            String sql = "INSERT INTO depozite (id_client, suma, dobanda_anuala, perioada_luni, data_crearii) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, clientId);
            stmt.setDouble(2, depozit.getSuma());
            stmt.setDouble(3, depozit.getDobandaAnuala());
            stmt.setInt(4, depozit.getPerioadaLuni());
            stmt.setDate(5, Date.valueOf(depozit.getDataCrearii()));

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // READ - toate depozitele clientului
    public List<Depozit> getDepoziteByClientId(int clientId) {
        List<Depozit> depozite = new ArrayList<>();
        try {
            String sql = "SELECT * FROM depozite WHERE id_client = ?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, clientId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Depozit d = new Depozit(
                        rs.getDouble("suma"),
                        rs.getDouble("dobanda_anuala"),
                        rs.getInt("perioada_luni"),
                        " - "
                );
                depozite.add(d);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return depozite;
    }

    // UPDATE - de exemplu update perioada
    public void updatePerioada(int clientId, int newPerioada) {
        try {
            String sql = "UPDATE depozite SET perioada_luni = ? WHERE id_client = ?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, newPerioada);
            stmt.setInt(2, clientId);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE - sterge toate depozitele clientului
    public void deleteDepoziteByClientId(int clientId) {
        try {
            String sql = "DELETE FROM depozite WHERE id_client = ?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, clientId);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

