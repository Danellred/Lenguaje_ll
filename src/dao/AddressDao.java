package dao;

import config.Conexion;
import models.Address;
import models.City;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AddressDao {

    // INSERTAR
    public boolean insert(Address address) {
        String sql = "INSERT INTO address (address, address2, district, city_id, postal_code, phone) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, address.getAddress());
            ps.setString(2, address.getAddress2());
            ps.setString(3, address.getDistrict());
            ps.setInt(4, address.getCity().getId());
            ps.setString(5, address.getPostalCode());
            ps.setString(6, address.getPhone());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // OBTENER POR ID
    public Address getById(int id) {
        String sql = "SELECT * FROM address WHERE address_id = ?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearAddress(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // LISTAR TODOS
    public List<Address> getAll() {
        List<Address> lista = new ArrayList<>();
        String sql = "SELECT * FROM address";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearAddress(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // ACTUALIZAR
    public boolean update(Address address) {
        String sql = "UPDATE address SET address=?, address2=?, district=?, city_id=?, "
                   + "postal_code=?, phone=? WHERE address_id=?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, address.getAddress());
            ps.setString(2, address.getAddress2());
            ps.setString(3, address.getDistrict());
            ps.setInt(4, address.getCity().getId());
            ps.setString(5, address.getPostalCode());
            ps.setString(6, address.getPhone());
            ps.setInt(7, address.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ELIMINAR
    public boolean delete(int id) {
        String sql = "DELETE FROM address WHERE address_id = ?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // MAPEAR 
    private Address mapearAddress(ResultSet rs) throws SQLException {
        Address a = new Address();

        a.setId(rs.getInt("address_id"));
        a.setAddress(rs.getString("address"));
        a.setAddress2(rs.getString("address2"));
        a.setDistrict(rs.getString("district"));

        City c = new City();
        c.setId(rs.getInt("city_id"));
        a.setCity(c);

        a.setPostalCode(rs.getString("postal_code"));
        a.setPhone(rs.getString("phone"));

        return a;
    }
}
