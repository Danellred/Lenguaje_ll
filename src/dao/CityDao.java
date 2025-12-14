package dao;


import config.Conexion;
import models.City;
import models.Country;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CityDao {

    // INSERTAR
    public boolean insert(City city) {
        String sql = "INSERT INTO city (city, country_id) VALUES (?, ?)";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, city.getCity());
            ps.setInt(2, city.getCountry().getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // OBTENER POR ID
    public City getById(int id) {
        String sql = "SELECT * FROM city WHERE city_id = ?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearCity(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // LISTAR TODOS
    public List<City> getAll() {
        List<City> lista = new ArrayList<>();
        String sql = "SELECT * FROM city";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearCity(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // ACTUALIZAR
    public boolean update(City city) {
        String sql = "UPDATE city SET city=?, country_id=? WHERE city_id=?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, city.getCity());
            ps.setInt(2, city.getCountry().getId());
            ps.setInt(3, city.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ELIMINAR
    public boolean delete(int id) {
        String sql = "DELETE FROM city WHERE city_id=?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // MAPEAR RESULTSET → OBJETO City
    private City mapearCity(ResultSet rs) throws SQLException {
        City city = new City();

        city.setId(rs.getInt("city_id"));
        city.setCity(rs.getString("city"));

        Country country = new Country();
        country.setId(rs.getInt("country_id"));
        city.setCountry(country);
         //last_update
      

        return city;
    }
}
