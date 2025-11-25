package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import db.Conexion;
import model.Prestamo;

public class PrestamoRepository {
    public void realizarPrestamo(String isbn, int socioId, Date fechaPrevista) {
        String sqlInsert = "INSERT INTO prestamos (libro_isbn, socio_id, fecha_prestamo, fecha_devolucion_prevista, estado) VALUES (?, ?, ?, ?, 'PRESTADO')";
        String sqlUpdateLibro = "UPDATE libros SET cantidad_disponible = cantidad_disponible - 1 WHERE isbn = ? AND cantidad_disponible > 0";

        try (Connection connection = Conexion.getConnection()) {

        PreparedStatement preparedStatementUpd = connection.prepareStatement(sqlUpdateLibro);
        preparedStatementUpd.setString(1, isbn);

        int filas = preparedStatementUpd.executeUpdate();
        if (filas == 0) {
            System.out.println("No hay ejemplares disponibles para ese libro");
            return;
        }

        PreparedStatement preparedStatementIns = connection.prepareStatement(sqlInsert);
        preparedStatementIns.setString(1, isbn);
        preparedStatementIns.setInt(2, socioId);
        preparedStatementIns.setDate(3, Date.valueOf(LocalDate.now()));
        preparedStatementIns.setDate(4, fechaPrevista);
        preparedStatementIns.executeUpdate();

        System.out.println("Prestamo ha sido registrado correctamente");

    } catch (Exception e) {
        e.printStackTrace();
    }
    }

    public void devolverPrestamo(int prestamoId) {
        String sqlGet = "SELECT libro_isbn FROM prestamos WHERE id = ? AND estado = 'PRESTADO'";
        String sqlUpdPrestamo = "UPDATE prestamos SET fecha_devolucion_real = ?, estado = 'DEVUELTO' WHERE id = ?";
        String sqlUpdLibro = "UPDATE libros SET cantidad_disponible = cantidad_disponible + 1 WHERE isbn = ?";

        try (Connection connection = Conexion.getConnection()) {

        PreparedStatement preparedStatementGet = connection.prepareStatement(sqlGet);
        preparedStatementGet.setInt(1, prestamoId);
        ResultSet resultSet = preparedStatementGet.executeQuery();

        if (!resultSet.next()) {
            System.out.println("No se ha encontrado el prestamo activo con ese ID");
            return;
        }

        String isbn = resultSet.getString("libro_isbn");

        PreparedStatement preparedStatementUpdPrest = connection.prepareStatement(sqlUpdPrestamo);
        preparedStatementUpdPrest.setDate(1, Date.valueOf(LocalDate.now()));
        preparedStatementUpdPrest.setInt(2, prestamoId);
        preparedStatementUpdPrest.executeUpdate();

        PreparedStatement preparedStatementUpdPrestUpdLibro = connection.prepareStatement(sqlUpdLibro);
        preparedStatementUpdPrestUpdLibro.setString(1, isbn);
        preparedStatementUpdPrestUpdLibro.executeUpdate();

        System.out.println("Libro ha sido devuelto correctamente");

    } catch (Exception e) {
        e.printStackTrace();
    }
    }

    public List<Prestamo> listarPrestamosActivos() {
        List<Prestamo> lista = new ArrayList<>();
        String sql = "SELECT * FROM prestamos WHERE estado = 'PRESTADO'";

        try (Connection connection = Conexion.getConnection()) {

        ResultSet resultSet = connection.createStatement().executeQuery(sql);

        while (resultSet.next()) {
            lista.add(new Prestamo(
                    resultSet.getInt("id"),
                    resultSet.getString("libro_isbn"),
                    resultSet.getInt("socio_id"),
                    resultSet.getDate("fecha_prestamo"),
                    resultSet.getDate("fecha_devolucion_prevista"),
                    resultSet.getDate("fecha_devolucion_real"),
                    resultSet.getString("estado")
            ));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return lista;
    }

    public List<Prestamo> listarPrestamosPorSocio(int socioId) {
        List<Prestamo> lista = new ArrayList<>();
        String sql = "SELECT * FROM prestamos WHERE socio_id = ?";

        try (Connection connection = Conexion.getConnection()) {

        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setInt(1, socioId);

        ResultSet resultSet = preparedStatement.executeQuery();

        while (resultSet.next()) {
            lista.add(new Prestamo(
                    resultSet.getInt("id"),
                    resultSet.getString("libro_isbn"),
                    resultSet.getInt("socio_id"),
                    resultSet.getDate("fecha_prestamo"),
                    resultSet.getDate("fecha_devolucion_prevista"),
                    resultSet.getDate("fecha_devolucion_real"),
                    resultSet.getString("estado")
            ));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return lista;
    }
}
