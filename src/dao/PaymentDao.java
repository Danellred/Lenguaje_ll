package dao;

import models.Payment;
import models.Customer;
import models.Staff;
import models.Rental;
import config.Conexion;

//import java.sql.Timestamp;


//import utils.Conexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PaymentDao {

    // INSERTAR
    public boolean insert(Payment payment) {
        String sql = "INSERT INTO payment (customer_id, staff_id, rental_id, amount, payment_date) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, payment.getCustomer().getId());
            ps.setInt(2, payment.getStaff().getId());
            ps.setInt(3, payment.getRental().getId());
            ps.setBigDecimal(4, payment.getAmount());
            ps.setTimestamp(5, Timestamp.valueOf(payment.getPaymentDate()));

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // OBTENER POR ID
    public Payment getById(int id) {
        String sql = "SELECT * FROM payment WHERE payment_id = ?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearPayment(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // LISTAR TODOS
    public List<Payment> getAll() {
        List<Payment> lista = new ArrayList<>();
        String sql = "SELECT * FROM payment";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearPayment(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // ACTUALIZAR
    public boolean update(Payment payment) {
        String sql = "UPDATE payment SET customer_id=?, staff_id=?, rental_id=?, amount=?, payment_date=? "
                + "WHERE payment_id=?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, payment.getCustomer().getId());
            ps.setInt(2, payment.getStaff().getId());
            ps.setInt(3, payment.getRental().getId());
            ps.setBigDecimal(4, payment.getAmount());
            ps.setTimestamp(5, Timestamp.valueOf(payment.getPaymentDate()));
            ps.setInt(6, payment.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ELIMINAR
    public boolean delete(int id) {
        String sql = "DELETE FROM payment WHERE payment_id = ?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // MAPEAR RESULTSET A OBJETO Payment
    private Payment mapearPayment(ResultSet rs) throws SQLException {
        Payment p = new Payment();

        p.setId(rs.getInt("payment_id"));

        // Relaciones básicas por ID (objetos vacíos, opcional mejorarlos luego)
        Customer c = new Customer();
        c.setId(rs.getInt("customer_id"));
        p.setCustomer(c);

        Staff s = new Staff();
        s.setId(rs.getInt("staff_id"));
        p.setStaff(s);

        Rental r = new Rental();
        r.setId(rs.getInt("rental_id"));
        p.setRental(r);

        p.setAmount(rs.getBigDecimal("amount"));
        p.setPaymentDate(rs.getTimestamp("payment_date").toLocalDateTime());


        return p;
    }
}
