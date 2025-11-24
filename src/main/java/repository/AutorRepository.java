package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import db.Conexion;
import model.Autor;

public class AutorRepository {

    public int insertarAutor(Autor autor) {
        String sql = "INSERT INTO autores (nombre, nacionalidad) VALUES (?, ?)";
        try (Connection connection = Conexion.getConnection()) {
        PreparedStatement preparedStatement = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
            preparedStatement.setString(1, autor.getNombre());
            preparedStatement.setString(2, autor.getNacionalidad());
            preparedStatement.executeUpdate();

            ResultSet resultSet = preparedStatement.getGeneratedKeys();
            if (resultSet.next()) {
                return resultSet.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    public Autor buscarPorId(int id) {
        String sql = "SELECT * FROM autores WHERE id = ?";
        try (Connection connection = Conexion.getConnection()) {
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                return new Autor(
                    resultSet.getInt("id"),
                    resultSet.getString("nombre"),
                    resultSet.getString("nacionalidad")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null; 
    }

    public Autor buscarPorNombre(String nombre) {
        String sql = "SELECT * FROM autores WHERE nombre = ?";
        try (Connection connection = Conexion.getConnection()) {

        PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, nombre);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                return new Autor(
                    resultSet.getInt("id"),
                    resultSet.getString("nombre"),
                    resultSet.getString("nacionalidad")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null; 
    }

    public List<Autor> listarTodos() {
        List<Autor> lista = new ArrayList<>();
        String sql = "SELECT * FROM autores";
        try (Connection connection = Conexion.getConnection()) {

            ResultSet resultSet = connection.createStatement().executeQuery(sql);

            while (resultSet.next()) {
                lista.add(new Autor(
                    resultSet.getInt("id"),
                    resultSet.getString("nombre"),
                    resultSet.getString("nacionalidad")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
}