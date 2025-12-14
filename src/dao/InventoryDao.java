package dao;

import config.Conexion;
import models.Inventory;
import models.Film;
import models.Store;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class InventoryDao {

    // INSERTAR
    public boolean insert(Inventory inventory) {
        String sql = "INSERT INTO inventory (film_id, store_id) VALUES (?, ?)";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, inventory.getFilm().getId());
            ps.setInt(2, inventory.getStore().getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // OBTENER POR ID
    public Inventory getById(int id) {
        String sql = "SELECT * FROM inventory WHERE inventory_id = ?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearInventory(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // LISTAR
    public List<Inventory> getAll() {
        List<Inventory> lista = new ArrayList<>();
        String sql = "SELECT * FROM inventory";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearInventory(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // ACTUALIZAR
    public boolean update(Inventory inventory) {
        String sql = "UPDATE inventory SET film_id=?, store_id=? WHERE inventory_id=?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, inventory.getFilm().getId());
            ps.setInt(2, inventory.getStore().getId());
            ps.setInt(3, inventory.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ELIMINAR
    public boolean delete(int id) {
        String sql = "DELETE FROM inventory WHERE inventory_id=?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // MAPEAR RESULTSET A OBJETO Inventory
    private Inventory mapearInventory(ResultSet rs) throws SQLException {
        Inventory inv = new Inventory();

        inv.setId(rs.getInt("inventory_id"));

        Film f = new Film();
        f.setId(rs.getInt("film_id"));
        inv.setFilm(f);

        Store s = new Store();
        s.setId(rs.getInt("store_id"));
        inv.setStore(s);

        Timestamp ts = rs.getTimestamp("last_update");
        if (ts != null) {
            inv.setLastUpdate(ts.toLocalDateTime());
        } else {
            inv.setLastUpdate(null);
        }

        return inv;
    }
}
