package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import db.Conexion;
import model.Socio;

public class SocioRepository {
    public int insertarSocio(Socio socio) {
        String sql = "INSERT INTO socios (nombre, apellido, dni, telefono) VALUES (?, ?, ?, ?)";
        try (Connection connection = Conexion.getConnection()) {

        PreparedStatement preparedStatement = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);

        preparedStatement.setString(1, socio.getNombre());
        preparedStatement.setString(2, socio.getApellido());
        preparedStatement.setString(3, socio.getDni());
        preparedStatement.setString(4, socio.getTelefono());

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

    public Socio buscarPorId(int id) {
        String sql = "SELECT * FROM socios WHERE id = ?";
        try (Connection connection = Conexion.getConnection()) {

        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setInt(1, id);

        ResultSet resultSet = preparedStatement.executeQuery();

        if (resultSet.next()) {
            return new Socio(
                resultSet.getInt("id"),
                resultSet.getString("nombre"),
                resultSet.getString("apellido"),
                resultSet.getString("dni"),
                resultSet.getString("telefono")
            );
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return null;
    }

    public Socio buscarPorDni(String dni) {
        String sql = "SELECT * FROM socios WHERE dni = ?";
        try (Connection connection = Conexion.getConnection()) {

        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setString(1, dni);

        ResultSet resultSet = preparedStatement.executeQuery();

        if (resultSet.next()) {
            return new Socio(
                resultSet.getInt("id"),
                resultSet.getString("nombre"),
                resultSet.getString("apellido"),
                resultSet.getString("dni"),
                resultSet.getString("telefono")
            );
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return null;
    }

    public List<Socio> listarTodos() {
        List<Socio> lista = new ArrayList<>();
        String sql = "SELECT * FROM socios";
        try (Connection connection = Conexion.getConnection()) {

        ResultSet resultSet = connection.createStatement().executeQuery(sql);

        while (resultSet.next()) {
            lista.add(new Socio(
                resultSet.getInt("id"),
                resultSet.getString("nombre"),
                resultSet.getString("apellido"),
                resultSet.getString("dni"),
                resultSet.getString("telefono")
            ));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return lista;
    }

    public void actualizarSocio(Socio s) {
        String sql = "UPDATE socios SET nombre = ?, apellido = ?, dni = ?, telefono = ? WHERE id = ?";
        try (Connection connection = Conexion.getConnection()) {

        PreparedStatement preparedStatement = connection.prepareStatement(sql);

        preparedStatement.setString(1, s.getNombre());
        preparedStatement.setString(2, s.getApellido());
        preparedStatement.setString(3, s.getDni());
        preparedStatement.setString(4, s.getTelefono());
        preparedStatement.setInt(5, s.getId());

        int filas = preparedStatement.executeUpdate();

        if (filas > 0) {
            System.out.println("Socio actualizado.");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
    }

    public boolean tienePrestamosPendientes(int socioId) {
        String sql = "SELECT COUNT(*) AS connection FROM prestamos WHERE socio_id = ? AND estado = 'PRESTADO'";
        try (Connection connection = Conexion.getConnection()) {

        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setInt(1, socioId);

        ResultSet resultSet = preparedStatement.executeQuery();

        if (resultSet.next()) {
            return resultSet.getInt("connection") > 0;
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return false;
    }

    public void eliminarSocio(int socioId) {
        if (tienePrestamosPendientes(socioId)) {
            System.out.println("No se puede dar de baja: el socio tiene préstamos pendientes.");
            return;
        }
        String sql = "DELETE FROM socios WHERE id = ?";
        try (Connection connection = Conexion.getConnection()) {

        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setInt(1, socioId);

        int filas = preparedStatement.executeUpdate();

        if (filas > 0) {
            System.out.println("Socio eliminado.");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
    }
}
