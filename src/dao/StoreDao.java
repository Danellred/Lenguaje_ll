package dao;

import config.Conexion;
import models.Store;
import models.Staff;
import models.Address;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class StoreDao {

    // INSERTAR
    public boolean insert(Store store) {
        String sql = "INSERT INTO store (manager_staff_id, address_id) VALUES (?, ?)";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, store.getManager().getId());
            ps.setInt(2, store.getAddress().getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // OBTENER POR ID
    public Store getById(int id) {
        String sql = "SELECT * FROM store WHERE store_id=?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearStore(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // LISTAR TODOS
    public List<Store> getAll() {
        List<Store> lista = new ArrayList<>();
        String sql = "SELECT * FROM store";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearStore(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // ACTUALIZAR
    public boolean update(Store store) {
        String sql = "UPDATE store SET manager_staff_id=?, address_id=? WHERE store_id=?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, store.getManager().getId());
            ps.setInt(2, store.getAddress().getId());
            ps.setInt(3, store.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ELIMINAR
    public boolean delete(int id) {
        String sql = "DELETE FROM store WHERE store_id=?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // MAPEAR RESULTSET A OBJETO Store
    private Store mapearStore(ResultSet rs) throws SQLException {
        Store store = new Store();

        store.setId(rs.getInt("store_id"));

        Staff manager = new Staff();
        manager.setId(rs.getInt("manager_staff_id"));
        store.setManager(manager);

        Address address = new Address();
        address.setId(rs.getInt("address_id"));
        store.setAddress(address);

        Timestamp ts = rs.getTimestamp("last_update");
        if (ts != null) {
            store.setLastUpdate(ts.toLocalDateTime());
        } else {
            store.setLastUpdate(null);
        }

        return store;
    }
}
