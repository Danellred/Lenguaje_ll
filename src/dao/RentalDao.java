package dao;

import config.Conexion;
import models.Rental;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RentalDao {

    private Conexion conexion;

    public RentalDao() {
        this.conexion = new Conexion();
    }

    // POST – Insertar nuevo alquiler
    public boolean post(Rental rental) {
        String sql = "INSERT INTO rental (rental_date, inventory_id, customer_id, return_date, staff_id, last_update) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setTimestamp(1, Timestamp.valueOf(rental.getRentalDate()));
            stmt.setInt(2, rental.getInventoryId());
            stmt.setInt(3, rental.getCustomerId());

            if (rental.getReturnDate() != null)
                stmt.setTimestamp(4, Timestamp.valueOf(rental.getReturnDate()));
            else
                stmt.setNull(4, Types.TIMESTAMP);

            stmt.setInt(5, rental.getStaffId());
            stmt.setTimestamp(6, Timestamp.valueOf(rental.getLastUpdate()));

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // GET – Obtener un rental por ID
    public Rental get(int id) {
        String sql = "SELECT * FROM rental WHERE rental_id = ?";
        Rental rental = null;

        try (Connection conn = conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                LocalDateTime returnDate = null;

                if (rs.getTimestamp("return_date") != null)
                    returnDate = rs.getTimestamp("return_date").toLocalDateTime();

                rental = new Rental(
                        rs.getInt("rental_id"),
                        rs.getTimestamp("rental_date").toLocalDateTime(),
                        rs.getInt("inventory_id"),
                        rs.getInt("customer_id"),
                        returnDate,
                        rs.getInt("staff_id"),
                        rs.getTimestamp("last_update").toLocalDateTime()
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return rental;
    }

    // GET ALL – Obtener todos los rentals
    public List<Rental> getAll() {
        List<Rental> lista = new ArrayList<>();
        String sql = "SELECT * FROM rental";

        try (Connection conn = conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                LocalDateTime returnDate = null;

                if (rs.getTimestamp("return_date") != null)
                    returnDate = rs.getTimestamp("return_date").toLocalDateTime();

                Rental rental = new Rental(
                        rs.getInt("rental_id"),
                        rs.getTimestamp("rental_date").toLocalDateTime(),
                        rs.getInt("inventory_id"),
                        rs.getInt("customer_id"),
                        returnDate,
                        rs.getInt("staff_id"),
                        rs.getTimestamp("last_update").toLocalDateTime()
                );

                lista.add(rental);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // PUT – Actualizar un rental
    public boolean put(Rental rental) {
        String sql = "UPDATE rental SET rental_date = ?, inventory_id = ?, customer_id = ?, "
                   + "return_date = ?, staff_id = ?, last_update = ? WHERE rental_id = ?";

        try (Connection conn = conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setTimestamp(1, Timestamp.valueOf(rental.getRentalDate()));
            stmt.setInt(2, rental.getInventoryId());
            stmt.setInt(3, rental.getCustomerId());

            if (rental.getReturnDate() != null)
                stmt.setTimestamp(4, Timestamp.valueOf(rental.getReturnDate()));
            else
                stmt.setNull(4, Types.TIMESTAMP);

            stmt.setInt(5, rental.getStaffId());
            stmt.setTimestamp(6, Timestamp.valueOf(rental.getLastUpdate()));
            stmt.setInt(7, rental.getId());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // DELETE – Marcar como inactivo usando el campo active de Entity
    public boolean delete(int id) {
        String sql = "UPDATE rental SET last_update = NOW() WHERE rental_id = ?";

        try (Connection conn = conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
