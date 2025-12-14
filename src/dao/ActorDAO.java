package dao;

import models.Actor;
import config.Conexion;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;




public class ActorDAO {
    
    public List<Actor> getAll() {
        List<Actor> actors = new ArrayList<>();

        String sql = "SELECT actor_id, first_name, last_name, last_update FROM actor";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Actor actor = new Actor(
                        rs.getInt("actor_id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("last_update")
                );
                actors.add(actor);
            }

        } catch (Exception e) {
            System.out.println("Error al obtener actores: " + e.getMessage());
        }

        return actors;
    }

    // ----------------------------------------------------------
    // BUSCAR POR ID
    // ----------------------------------------------------------
    public Actor getById(int id) {
        Actor actor = null;
        String sql = "SELECT actor_id, first_name, last_name, last_update FROM actor WHERE actor_id = ?";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    actor = new Actor(
                            rs.getInt("actor_id"),
                            rs.getString("first_name"),
                            rs.getString("last_name"),
                            rs.getString("last_update")
                    );
                }
            }

        } catch (Exception e) {
            System.out.println("Error al buscar actor: " + e.getMessage());
        }

        return actor;
    }

    // ----------------------------------------------------------
    // INSERTAR ACTOR
    // ----------------------------------------------------------
    public boolean insert(Actor actor) {
        String sql = "INSERT INTO actor (first_name, last_name, last_update) VALUES (?, ?, ?)";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, actor.getFirstName());
            stmt.setString(2, actor.getLastName());
            stmt.setString(3, actor.getLastUpdate());

            return stmt.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error al insertar actor: " + e.getMessage());
            return false;
        }
    }

    // ----------------------------------------------------------
    // ACTUALIZAR ACTOR
    // ----------------------------------------------------------
    public boolean update(Actor actor) {
        String sql = "UPDATE actor SET first_name=?, last_name=?, last_update=? WHERE actor_id=?";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, actor.getFirstName());
            stmt.setString(2, actor.getLastName());
            stmt.setString(3, actor.getLastUpdate());
            stmt.setInt(4, actor.getId());

            return stmt.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error al actualizar actor: " + e.getMessage());
            return false;
        }
    }

    // ----------------------------------------------------------
    // ELIMINAR ACTOR
    // ----------------------------------------------------------
    public boolean delete(int id) {
        String sql = "DELETE FROM actor WHERE actor_id = ?";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error al eliminar actor: " + e.getMessage());
            return false;
        }
    }
    
    
}
