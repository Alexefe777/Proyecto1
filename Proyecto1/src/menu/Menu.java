package menu;
import model.Libro;
import model.Usuario;
import service.BibliotecaService;

import java.util.Scanner;
public class Menu {
    private BibliotecaService bibliotecaService;
    private Scanner scanner;

    public Menu() {
        bibliotecaService = new BibliotecaService();
        scanner = new Scanner(System.in);
    }

    public void iniciar() {

        int opcion;

        do {

            System.out.println("\n===== BIBLIOTECA UNIVERSITARIA =====");
            System.out.println("1. Registrar libro");
            System.out.println("2. Registrar usuario");
            System.out.println("3. Buscar libro");
            System.out.println("4. Mostrar libros");
            System.out.println("5. Registrar prestamo");
            System.out.println("6. Registrar devolucion");
            System.out.println("7. Mostrar prestamos");
            System.out.println("8. Mostrar historial");
            System.out.println("9. Mostrar cola de espera");
            System.out.println("10. Mostrar usuarios");
            System.out.println("11. Buscar usuario");
            System.out.println("12. Eliminar libro");
            System.out.println("13. Recorrido InOrder");
            System.out.println("14. Recorrido PreOrder");
            System.out.println("15. Recorrido PostOrder");
            System.out.println("16. Relacionar libros");
            System.out.println("17. Mostrar recomendaciones");
            System.out.println("18. Mostrar matriz de relaciones");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {

                case 1:
                    registrarLibro();
                    break;

                case 2:
                    registrarUsuario();
                    break;

                case 3:
                    buscarLibro();
                    break;

                case 4:
                    bibliotecaService.mostrarLibros();
                    break;

                case 5:
                    registrarPrestamo();
                    break;

                case 6:
                    registrarDevolucion();
                    break;

                case 7:
                    bibliotecaService.mostrarPrestamos();
                    break;

                case 8:
                    bibliotecaService.mostrarHistorial();
                    break;

                case 9:
                    bibliotecaService.mostrarColaEspera();
                    break;

                case 10:
                    bibliotecaService.mostrarUsuarios();
                    break;

                case 11:
                    buscarUsuario();
                    break;

                case 12:
                    eliminarLibro();
                    break;

                case 13:
                    bibliotecaService.mostrarLibrosInOrder();
                    break;

                case 14:
                    bibliotecaService.mostrarLibrosPreOrder();
                    break;

                case 15:
                    bibliotecaService.mostrarLibrosPostOrder();
                    break;

                case 16:
                    relacionarLibros();
                    break;

                case 17:
                    mostrarRecomendaciones();
                    break;

                case 18:
                    bibliotecaService.mostrarMatrizRelaciones();
                    break;

                case 0:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opcion invalida.");
            }

        } while (opcion != 0);
    }

    private void registrarLibro() {

        System.out.print("Codigo: ");
        int codigo = scanner.nextInt();
        scanner.nextLine();

        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();

        System.out.print("Titulo: ");
        String titulo = scanner.nextLine();

        System.out.print("Autor: ");
        String autor = scanner.nextLine();

        System.out.print("Categoria: ");
        String categoria = scanner.nextLine();

        Libro libro = new Libro(
                codigo,
                isbn,
                titulo,
                autor,
                categoria,
                true
        );

        bibliotecaService.registrarLibro(libro);
    }

    private void registrarUsuario() {

        System.out.print("ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Carrera: ");
        String carrera = scanner.nextLine();

        Usuario usuario = new Usuario(
                id,
                nombre,
                carrera
        );

        bibliotecaService.registrarUsuario(usuario);
    }

    private void buscarLibro() {

        System.out.print("Codigo del libro: ");
        int codigo = scanner.nextInt();

        Libro libro =
                bibliotecaService.buscarLibroPorCodigo(codigo);

        if (libro == null) {

            System.out.println("Libro no encontrado.");

        } else {

            System.out.println(libro);
        }
    }

    private void buscarUsuario() {

        System.out.print("ID del usuario: ");
        int id = scanner.nextInt();

        Usuario usuario =
                bibliotecaService.buscarUsuario(id);

        if (usuario == null) {

            System.out.println("Usuario no encontrado.");

        } else {

            System.out.println(usuario);
        }
    }

    private void eliminarLibro() {

        System.out.print("Codigo del libro: ");
        int codigo = scanner.nextInt();

        bibliotecaService.eliminarLibro(codigo);
    }

    private void registrarPrestamo() {

        System.out.print("ID Prestamo: ");
        int idPrestamo = scanner.nextInt();

        System.out.print("ID Usuario: ");
        int idUsuario = scanner.nextInt();

        System.out.print("Codigo Libro: ");
        int codigoLibro = scanner.nextInt();

        scanner.nextLine();

        System.out.print("Fecha: ");
        String fecha = scanner.nextLine();

        bibliotecaService.registrarPrestamo(
                idPrestamo,
                idUsuario,
                codigoLibro,
                fecha
        );
    }

    private void registrarDevolucion() {

        System.out.print("ID Prestamo: ");
        int idPrestamo = scanner.nextInt();

        bibliotecaService.registrarDevolucion(idPrestamo);
    }

    private void relacionarLibros() {

        System.out.print("Codigo del primer libro: ");
        int codigo1 = scanner.nextInt();

        System.out.print("Codigo del segundo libro: ");
        int codigo2 = scanner.nextInt();

        bibliotecaService.relacionarLibros(
                codigo1,
                codigo2
        );
    }

    private void mostrarRecomendaciones() {

        System.out.print("Codigo del libro: ");
        int codigo = scanner.nextInt();

        bibliotecaService.mostrarRecomendaciones(
                codigo
        );
    }
}
