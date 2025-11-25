package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import db.Conexion;
import model.Libro;

public class LibroRepository {
    public void insertarLibro(Libro libro) {
        String sql = "INSERT INTO libros (isbn, titulo, autor_id, ano_publicacion, cantidad_total, cantidad_disponible) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection connection = Conexion.getConnection()) {

        PreparedStatement preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setString(1, libro.getIsbn());
            preparedStatement.setString(2, libro.getTitulo());

            if (libro.getAutorId() != null) {
                preparedStatement.setInt(3, libro.getAutorId());
            } else {
                preparedStatement.setNull(3, java.sql.Types.INTEGER);
            }

            if (libro.getAñoPublicacion() != null) {
                preparedStatement.setInt(4, libro.getAñoPublicacion());
            } else {
                preparedStatement.setNull(4, java.sql.Types.INTEGER);
            }

            preparedStatement.setInt(5, libro.getCantidadTotal());
            preparedStatement.setInt(6, libro.getCantidadDisponible());

            preparedStatement.executeUpdate();
            System.out.println("Libro ha sido insertado correctamente");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Libro buscarPorIsbn(String isbn) {
        String sql = "SELECT * FROM libros WHERE isbn = ?";
        try (Connection connection = Conexion.getConnection()) {

        PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, isbn);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                return new Libro(
                    resultSet.getString("isbn"),
                    resultSet.getString("titulo"),
                    resultSet.getInt("autor_id"),
                    resultSet.getInt("ano_publicacion"),
                    resultSet.getInt("cantidad_total"),
                    resultSet.getInt("cantidad_disponible")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public List<Libro> listarTodos() {
        List<Libro> lista = new ArrayList<>();
        String sql = "SELECT * FROM libros";
        try (Connection connection = Conexion.getConnection()) {

            ResultSet resultSet = connection.createStatement().executeQuery(sql);

            while (resultSet.next()) {

                lista.add(new Libro(
                    resultSet.getString("isbn"),
                    resultSet.getString("titulo"),
                    resultSet.getInt("autor_id"),
                    resultSet.getInt("ano_publicacion"),
                    resultSet.getInt("cantidad_total"),
                    resultSet.getInt("cantidad_disponible")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    public void actualizarLibro(Libro libro) {
        String sql = "UPDATE libros SET titulo = ?, autor_id = ?, ano_publicacion = ?, cantidad_total = ?, cantidad_disponible = ? WHERE isbn = ?";
        try (Connection connection = Conexion.getConnection()) {

        PreparedStatement preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setString(1, libro.getTitulo());

            if (libro.getAutorId() != null) {
                preparedStatement.setInt(2, libro.getAutorId());
            } else {
                preparedStatement.setNull(2, java.sql.Types.INTEGER);
            }

            if (libro.getAñoPublicacion() != null) {
                preparedStatement.setInt(3, libro.getAñoPublicacion());
            } else {
                preparedStatement.setNull(3, java.sql.Types.INTEGER);
            }

            preparedStatement.setInt(4, libro.getCantidadTotal());
            preparedStatement.setInt(5, libro.getCantidadDisponible());
            preparedStatement.setString(6, libro.getIsbn());

            int filas = preparedStatement.executeUpdate();

            if (filas > 0) {
                System.out.println("Libro ha sido actualizado correctamente");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean tienePrestamosActivos(String isbn) {
        String sql = "SELECT COUNT(*) AS connection FROM prestamos WHERE libro_isbn = ? AND estado = 'PRESTADO'";
        try (Connection connection = Conexion.getConnection()) {

        PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, isbn);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                return resultSet.getInt("connection") > 0;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public void eliminarLibro(String isbn) {
        if (tienePrestamosActivos(isbn)) {
            System.out.println("El libro no se puede eliminar porque tiene préstamos activos");
            return;
        }

        String sql = "DELETE FROM libros WHERE isbn = ?";
        try (Connection connection = Conexion.getConnection()) {

        PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, isbn);

            int filas = preparedStatement.executeUpdate();

            if (filas > 0) {
                System.out.println("Libro eliminado.");
            } else {
                System.out.println("No se ha encontrado el libro");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
