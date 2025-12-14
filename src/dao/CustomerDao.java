package dao;

import models.Customer;
import config.Conexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerDao {

    private Conexion conexion;

    public CustomerDao() {
        this.conexion = new Conexion();
    }

    // POST – Crear nuevo registro
    public boolean post(Customer customer) {
        String sql = "INSERT INTO customer (store_id, first_name, last_name, email, address_id, active, create_date, last_update) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, customer.getStoreId());
            stmt.setString(2, customer.getFirstName());
            stmt.setString(3, customer.getLastName());
            stmt.setString(4, customer.getEmail());
            stmt.setInt(5, customer.getAddressId());
            stmt.setBoolean(6, customer.isActive());
            stmt.setTimestamp(7, Timestamp.valueOf(customer.getCreateDate()));
            stmt.setTimestamp(8, Timestamp.valueOf(customer.getLastUpdate()));

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // GET – Buscar por ID
    public Customer get(int id) {
        String sql = "SELECT * FROM customer WHERE customer_id = ?";
        Customer customer = null;

        try (Connection conn = conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                customer = new Customer(
                        rs.getInt("customer_id"),
                        rs.getInt("store_id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("email"),
                        rs.getInt("address_id"),
                        rs.getTimestamp("create_date").toLocalDateTime(),
                        rs.getTimestamp("last_update").toLocalDateTime()
                );
                customer.setActive(rs.getBoolean("active"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return customer;
    }

    // GET ALL – Listar todos
    public List<Customer> getAll() {
        List<Customer> lista = new ArrayList<>();
        String sql = "SELECT * FROM customer";

        try (Connection conn = conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Customer customer = new Customer(
                        rs.getInt("customer_id"),
                        rs.getInt("store_id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("email"),
                        rs.getInt("address_id"),
                        rs.getTimestamp("create_date").toLocalDateTime(),
                        rs.getTimestamp("last_update").toLocalDateTime()
                );
                customer.setActive(rs.getBoolean("active"));
                lista.add(customer);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // PUT – Actualizar
    public boolean put(Customer customer) {
        String sql = "UPDATE customer SET store_id = ?, first_name = ?, last_name = ?, email = ?, "
                   + "address_id = ?, active = ?, last_update = ? WHERE customer_id = ?";

        try (Connection conn = conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, customer.getStoreId());
            stmt.setString(2, customer.getFirstName());
            stmt.setString(3, customer.getLastName());
            stmt.setString(4, customer.getEmail());
            stmt.setInt(5, customer.getAddressId());
            stmt.setBoolean(6, customer.isActive());
            stmt.setTimestamp(7, Timestamp.valueOf(customer.getLastUpdate()));
            stmt.setInt(8, customer.getId());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // DELETE – Marcar inactivo
    public boolean delete(int id) {
        String sql = "UPDATE customer SET active = 0 WHERE customer_id = ?";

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
