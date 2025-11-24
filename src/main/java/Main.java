import java.time.LocalDate;
import java.util.Scanner;
import java.sql.Date;

import model.Autor;
import model.Libro;
import model.Socio;
import repository.AutorRepository;
import repository.LibroRepository;
import repository.PrestamoRepository;
import repository.SocioRepository;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final AutorRepository autorRepo = new AutorRepository();
    private static final LibroRepository libroRepo = new LibroRepository();
    private static final SocioRepository socioRepo = new SocioRepository();
    private static final PrestamoRepository prestamoRepo = new PrestamoRepository();

    public static void main(String[] args) {

        int opcion;

        do {
            System.out.println("\nBIBLIOTECA");
            System.out.println("1. Autores");
            System.out.println("2. Libros");
            System.out.println("3. Socios");
            System.out.println("4. Prestamos");
            System.out.println("5. Salir");

            opcion = scanner.nextInt();
            scanner.nextLine(); 

            switch (opcion) {
                case 1:
                    menuAutores();
                    break;
                case 2:
                    menuLibros();
                    break;
                case 3:
                    menuSocios();
                    break;
                case 4:
                    menuPrestamos();
                    break;
                case 5:
                    System.out.println("Saliendo");
                    break;
                default:
                    System.out.println("Opcion invalida");
            }

        } while (opcion != 5);
    }

    //-- MENU AUTORES
    private static void menuAutores() {
        int opcion;

        do {
            System.out.println("\nMENU AUTORES");
            System.out.println("1. Registrar autor");
            System.out.println("2. Buscar autor por ID");
            System.out.println("3. Buscar autor por nombre");
            System.out.println("4. Listar todos");
            System.out.println("5. Volver");

            opcion = scanner.nextInt();
            scanner.nextLine(); 

            switch (opcion) {
                case 1:
                    registrarAutor();
                    break;
                case 2:
                    buscarAutorPorId();
                    break;
                case 3:
                    buscarAutorPorNombre();
                    break;
                case 4:
                    listarAutores();
                    break;
                case 5:
                    break;
                default:
                    System.out.println("Opcion invalida");
            }

        } while (opcion != 5);
    }

    private static void registrarAutor() {
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Nacionalidad: ");
        String nacionalidad = scanner.nextLine();

        Autor autor = new Autor(nombre, nacionalidad);
        int id = autorRepo.insertarAutor(autor);

        System.out.println("Autor registrado con ID: " + id);
    }

    private static void buscarAutorPorId() {
        System.out.print("ID del autor: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Autor autor = autorRepo.buscarPorId(id);

        if (autor == null) {
            System.out.println("Autor no encontrado.");
        } else {
            System.out.println("Autor encontrado: " +
                               autor.getNombre() + " - " + autor.getNacionalidad());
        }
    }

    private static void buscarAutorPorNombre() {
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        Autor autor = autorRepo.buscarPorNombre(nombre);

        if (autor == null) {
            System.out.println("Autor no encontrado");
        } else {
            System.out.println("ID: " + autor.getId() +
                               "  Nombre: " + autor.getNombre());
        }
    }
  
    private static void listarAutores() {
        System.out.println("\nLISTA AUTORES");

        autorRepo.listarTodos().forEach(autor ->
            System.out.println(autor.getId() + " - " +
                               autor.getNombre() + " (" + autor.getNacionalidad() + ")")
        );
    }

    //-- MENU LIBROS
    private static void menuLibros() {
        int opcion;

        do {
            System.out.println("\nMENU LIBROS");
            System.out.println("1. Registrar libro");
            System.out.println("2. Buscar libro por ISBN");
            System.out.println("3. Listar todos");
            System.out.println("4. Modificar libro");
            System.out.println("5. Eliminar libro");
            System.out.println("6. Volver");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    registrarLibro();
                    break;
                case 2:
                    buscarLibroPorIsbn(); 
                    break;
                case 3:
                    listarLibros(); 
                    break;
                case 4:
                    modificarLibro(); 
                    break;
                case 5:
                    eliminarLibro(); 
                    break;
                case 6:
                    break;
                default: 
                System.out.println("Opcion invalida");
            }

        } while (opcion != 6);
    }

    private static void registrarLibro() {
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();

        System.out.print("Titulo: ");
        String titulo = scanner.nextLine();

        System.out.print("ID del autor: ");
        int autorId = scanner.nextInt();
        scanner.nextLine();

        if (autorId == 0) {
            registrarAutor();
            System.out.print("Ingrese otra ves el ID del autor que ha creado: ");
            autorId = scanner.nextInt();
            scanner.nextLine();
        }

        System.out.print("Año publicacion: ");
        int año = scanner.nextInt();

        System.out.print("Cantidad total: ");
        int total = scanner.nextInt();

        Libro libro = new Libro(isbn, titulo, autorId, año, total, total);
        libroRepo.insertarLibro(libro);
    }

    private static void buscarLibroPorIsbn() {
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();

        Libro l = libroRepo.buscarPorIsbn(isbn);

        if (l == null) System.out.println("No encontrado");
        else
            System.out.println("Título: " + l.getTitulo() + " Disponible: " + l.getCantidadDisponible());
    }

    private static void listarLibros() {
        System.out.println("\nLISTA LIBROS");
        libroRepo.listarTodos().forEach(
                l -> System.out.println(l.getIsbn() + " - " + l.getTitulo() + " Disponible: " + l.getCantidadDisponible())
        );
    }

    private static void modificarLibro() {
        System.out.print("ISBN del libro a modificar: ");
        String isbn = scanner.nextLine();

        Libro l = libroRepo.buscarPorIsbn(isbn);
        if (l == null) {
            System.out.println("No existe ese libro.");
            return;
        }

        System.out.print("Nuevo título (" + l.getTitulo() + "): ");
        String nuevoTitulo = scanner.nextLine();
        if (!nuevoTitulo.isBlank()) l.setTitulo(nuevoTitulo);

        System.out.print("Nuevo año (" + l.getAñoPublicacion() + "): ");
        int nuevoAño = scanner.nextInt();

        l.setAñoPublicacion(nuevoAño);

        libroRepo.actualizarLibro(l);
    }

    private static void eliminarLibro() {
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();

        libroRepo.eliminarLibro(isbn);
    }

    //-- MENU SOCIOS
    private static void menuSocios() {
        int opcion;

        do {
            System.out.println("\nMENU SOCIOS");
            System.out.println("1. Registrar socio");
            System.out.println("2. Buscar socio por ID");
            System.out.println("3. Buscar socio por DNI");
            System.out.println("4. Listar todos");
            System.out.println("5. Modificar socio");
            System.out.println("6. Eliminar socio");
            System.out.println("7. Volver");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1: 
                    registrarSocio(); 
                    break;
                case 2: 
                    buscarSocioPorId(); 
                    break;
                case 3: 
                    buscarSocioPorDni(); 
                    break;
                case 4: 
                    listarSocios(); 
                    break;
                case 5: 
                    modificarSocio(); 
                    break;
                case 6: 
                    eliminarSocio(); 
                    break;
                case 7: 
                    break;
                default: 
                System.out.println("Opcion invalida");
            }

        } while (opcion != 7);
    }

    private static void registrarSocio() {
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Apellido: ");
        String apellido = scanner.nextLine();

        System.out.print("DNI: ");
        String dni = scanner.nextLine();

        System.out.print("Teléfono: ");
        String tel = scanner.nextLine();

        Socio s = new Socio(nombre, apellido, dni, tel);
        int id = socioRepo.insertarSocio(s);

        System.out.println("Socio registrado con ID: " + id);
    }

    private static void buscarSocioPorId() {
        System.out.print("ID: ");
        int id = scanner.nextInt();

        Socio s = socioRepo.buscarPorId(id);

        if (s == null) System.out.println("No encontrado");
        else System.out.println(s.getNombre() + " " + s.getApellido());
    }

    private static void buscarSocioPorDni() {
        System.out.print("DNI: ");
        String dni = scanner.nextLine();

        Socio s = socioRepo.buscarPorDni(dni);

        if (s == null) System.out.println("No encontrado");
        else System.out.println("ID: " + s.getId() + " Nombre: " + s.getNombre());
    }

    private static void listarSocios() {
        System.out.println("\nLISTA SOCIOS");
        socioRepo.listarTodos().forEach(
                s -> System.out.println(s.getId() + " - " + s.getNombre() + " " + s.getApellido())
        );
    }

    private static void modificarSocio() {
        System.out.print("ID del socio: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Socio s = socioRepo.buscarPorId(id);
        if (s == null) {
            System.out.println("No existe");
            return;
        }

        System.out.print("Nuevo nombre (" + s.getNombre() + "): ");
        String nom = scanner.nextLine();
        if (!nom.isBlank()) s.setNombre(nom);

        System.out.print("Nuevo apellido (" + s.getApellido() + "): ");
        String ape = scanner.nextLine();
        if (!ape.isBlank()) s.setApellido(ape);

        socioRepo.actualizarSocio(s);
    }

    private static void eliminarSocio() {
        System.out.print("ID: ");
        int id = scanner.nextInt();

        socioRepo.eliminarSocio(id);
    }

    //-- MENU PRESTAMOS
    private static void menuPrestamos() {
        int opcion;

        do {
            System.out.println("\nMENU PRESTAMOS");
            System.out.println("1. Realizar prestamo");
            System.out.println("2. Devolver libro");
            System.out.println("3. Listar prestamos activos");
            System.out.println("4. Listar prestamos por socio");
            System.out.println("5. Volver");
            System.out.print("Seleccione: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1: 
                    realizarPrestamo(); 
                    break;
                case 2: 
                    devolverPrestamo(); 
                    break;
                case 3: 
                    listarPrestamosActivos(); 
                    break;
                case 4: 
                    listarPrestamosPorSocio(); 
                    break;
                case 5: 
                    break;
                default: 
                    System.out.println("Opcion invalida");
            }

        } while (opcion != 5);
    }

    private static void realizarPrestamo() {
        System.out.print("ISBN del libro: ");
        String isbn = scanner.nextLine();

        System.out.print("ID del socio: ");
        int socioId = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Dias de prestamo: ");
        int dias = scanner.nextInt();
        scanner.nextLine();

        Date fechaPrevista = Date.valueOf(LocalDate.now().plusDays(dias));

        prestamoRepo.realizarPrestamo(isbn, socioId, fechaPrevista);
    }

    private static void devolverPrestamo() {
        System.out.print("ID del préstamo: ");
        int id = scanner.nextInt();

        prestamoRepo.devolverPrestamo(id);
    }

    private static void listarPrestamosActivos() {
        System.out.println("\nPRESTAMOS ACTIVOS");
        prestamoRepo.listarPrestamosActivos().forEach(
                p -> System.out.println("ID " + p.getId() + " — ISBN: " + p.getLibroIsbn() + " — Socio: " + p.getSocioId())
        );
    }

    private static void listarPrestamosPorSocio() {
        System.out.print("ID del socio: ");
        int id = scanner.nextInt();

        prestamoRepo.listarPrestamosPorSocio(id).forEach(
                p -> System.out.println("ID prestamo: " + p.getId() + " — Estado: " + p.getEstado())
        );
    }
}
