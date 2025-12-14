package dao;

import models.Film;

import config.Conexion;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FilmDAO {
    // ----------------------------------------------------------
    // LISTAR TODAS LAS PELÍCULAS
    // ----------------------------------------------------------
    public List<Film> getAll() {
        List<Film> films = new ArrayList<>();

        String sql = """
                SELECT film_id, title, description, release_year,
                       language_id, rental_duration, rental_rate,
                       length, replacement_cost, rating, last_update
                FROM film
                """;

        try ( Connection conn = Conexion.getConexion();

             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Film film = new Film(
                        rs.getInt("film_id"),
                        rs.getString("title"),
                        rs.getString("description"),
                        rs.getInt("release_year"),
                        rs.getInt("language_id"),
                        rs.getInt("rental_duration"),
                        rs.getDouble("rental_rate"),
                        rs.getInt("length"),
                        rs.getDouble("replacement_cost"),
                        rs.getString("rating"),
                        rs.getString("last_update")
                );
                films.add(film);
            }

        } catch (Exception e) {
            System.out.println("Error al obtener películas: " + e.getMessage());
        }

        return films;
    }

    // ----------------------------------------------------------
    // BUSCAR PELÍCULA POR ID
    // ----------------------------------------------------------
    public Film getById(int id) {
        Film film = null;

        String sql = """
                SELECT film_id, title, description, release_year,
                       language_id, rental_duration, rental_rate,
                       length, replacement_cost, rating, last_update
                FROM film
                WHERE film_id = ?
                """;

        try (Connection conn = Conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    film = new Film(
                            rs.getInt("film_id"),
                            rs.getString("title"),
                            rs.getString("description"),
                            rs.getInt("release_year"),
                            rs.getInt("language_id"),
                            rs.getInt("rental_duration"),
                            rs.getDouble("rental_rate"),
                            rs.getInt("length"),
                            rs.getDouble("replacement_cost"),
                            rs.getString("rating"),
                            rs.getString("last_update")
                    );
                }
            }

        } catch (Exception e) {
            System.out.println("Error al buscar película: " + e.getMessage());
        }

        return film;
    }

    // ----------------------------------------------------------
    // INSERTAR PELÍCULA
    // ----------------------------------------------------------
    public boolean insert(Film film) {
        String sql = """
                INSERT INTO film (title, description, release_year,
                                  language_id, rental_duration, rental_rate,
                                  length, replacement_cost, rating, last_update)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = Conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, film.getTitle());
            stmt.setString(2, film.getDescription());
            stmt.setInt(3, film.getReleaseYear());
            stmt.setInt(4, film.getLanguageId());
            stmt.setInt(5, film.getRentalDuration());
            stmt.setDouble(6, film.getRentalRate());
            stmt.setInt(7, film.getLength());
            stmt.setDouble(8, film.getReplacementCost());
            stmt.setString(9, film.getRating());
            stmt.setString(10, film.getLastUpdate());

            return stmt.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error al insertar película: " + e.getMessage());
            return false;
        }
    }

    // ----------------------------------------------------------
    // ACTUALIZAR PELÍCULA
    // ----------------------------------------------------------
    public boolean update(Film film) {
        String sql = """
                UPDATE film
                SET title=?, description=?, release_year=?, language_id=?, 
                    rental_duration=?, rental_rate=?, length=?, 
                    replacement_cost=?, rating=?, last_update=?
                WHERE film_id=?
                """;

        try (Connection conn = Conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, film.getTitle());
            stmt.setString(2, film.getDescription());
            stmt.setInt(3, film.getReleaseYear());
            stmt.setInt(4, film.getLanguageId());
            stmt.setInt(5, film.getRentalDuration());
            stmt.setDouble(6, film.getRentalRate());
            stmt.setInt(7, film.getLength());
            stmt.setDouble(8, film.getReplacementCost());
            stmt.setString(9, film.getRating());
            stmt.setString(10, film.getLastUpdate());
            stmt.setInt(11, film.getId());

            return stmt.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error al actualizar película: " + e.getMessage());
            return false;
        }
    }

    // ----------------------------------------------------------
    // ELIMINAR PELÍCULA
    // ----------------------------------------------------------
    public boolean delete(int id) {
        String sql = "DELETE FROM film WHERE film_id = ?";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error al eliminar película: " + e.getMessage());
            return false;
        }
    }
    
}
