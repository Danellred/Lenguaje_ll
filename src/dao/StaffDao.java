package dao;

import config.Conexion;
import models.Staff;
import models.Address;
import models.Store;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StaffDao {

    // INSERTAR
    public boolean insert(Staff staff) {
        String sql = "INSERT INTO staff (first_name, last_name, address_id, email, store_id, active, username, password) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, staff.getFirstName());
            ps.setString(2, staff.getLastName());
            ps.setInt(3, staff.getAddress().getId());
            ps.setString(4, staff.getEmail());
            ps.setInt(5, staff.getStore().getId());
            ps.setBoolean(6, staff.isActive());
            ps.setString(7, staff.getUsername());
            ps.setString(8, staff.getPassword());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // OBTENER POR ID
    public Staff getById(int id) {
        String sql = "SELECT * FROM staff WHERE staff_id=?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearStaff(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // LISTAR TODOS
    public List<Staff> getAll() {
        List<Staff> lista = new ArrayList<>();
        String sql = "SELECT * FROM staff";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearStaff(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // ACTUALIZAR
    public boolean update(Staff staff) {
        String sql = "UPDATE staff SET first_name=?, last_name=?, address_id=?, email=?, store_id=?, active=?, username=?, password=? "
                   + "WHERE staff_id=?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, staff.getFirstName());
            ps.setString(2, staff.getLastName());
            ps.setInt(3, staff.getAddress().getId());
            ps.setString(4, staff.getEmail());
            ps.setInt(5, staff.getStore().getId());
            ps.setBoolean(6, staff.isActive());
            ps.setString(7, staff.getUsername());
            ps.setString(8, staff.getPassword());
            ps.setInt(9, staff.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ELIMINAR
    public boolean delete(int id) {
        String sql = "DELETE FROM staff WHERE staff_id=?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // MAPEAR RESULTSET A OBJETO Staff
    private Staff mapearStaff(ResultSet rs) throws SQLException {
        Staff s = new Staff();

        s.setId(rs.getInt("staff_id"));
        s.setFirstName(rs.getString("first_name"));
        s.setLastName(rs.getString("last_name"));

        Address a = new Address();
        a.setId(rs.getInt("address_id"));
        s.setAddress(a);

        Store store = new Store();
        store.setId(rs.getInt("store_id"));
        s.setStore(store);

        s.setEmail(rs.getString("email"));
        s.setActive(rs.getBoolean("active"));
        s.setUsername(rs.getString("username"));
        s.setPassword(rs.getString("password"));

        Timestamp ts = rs.getTimestamp("last_update");
        if (ts != null) {
            s.setLastUpdate(ts.toLocalDateTime());
        } else {
            s.setLastUpdate(null);
        }

        return s;
    }
}
