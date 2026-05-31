package service;
import model.Accion;
import model.Libro;
import model.Prestamo;
import model.Usuario;
import structures.BSTLibros;
import structures.ColaEspera;
import structures.GrafoLibros;
import structures.ListaPrestamos;
import structures.PilaHistorial;

import java.util.HashMap;

public class BibliotecaService {

    private BSTLibros arbolLibros;
    private ListaPrestamos listaPrestamos;
    private PilaHistorial historial;
    private GrafoLibros grafoLibros;

    private HashMap<Integer, Usuario> usuarios;
    private HashMap<String, Libro> librosPorISBN;

    private ColaEspera colaEspera;

    public BibliotecaService() {

        arbolLibros = new BSTLibros();
        listaPrestamos = new ListaPrestamos();
        historial = new PilaHistorial();
        grafoLibros = new GrafoLibros(100);

        usuarios = new HashMap<>();
        librosPorISBN = new HashMap<>();

        colaEspera = new ColaEspera();
    }

    public void registrarLibro(Libro libro) {

        arbolLibros.insertar(libro);

        librosPorISBN.put(
                libro.getIsbn(),
                libro
        );

        grafoLibros.agregarLibro(libro);

        historial.push(
                new Accion(
                        "Libro registrado: "
                                + libro.getTitulo()
                )
        );
    }

    public void registrarUsuario(Usuario usuario) {

        usuarios.put(usuario.getId(), usuario);

        historial.push(
                new Accion("Usuario registrado: " + usuario.getNombre())
        );
    }
    public Libro buscarLibroPorCodigo(int codigo) {

        return arbolLibros.buscar(codigo);
    }

    public Libro buscarLibroPorISBN(String isbn) {

        return librosPorISBN.get(isbn);
    }

    public Usuario buscarUsuario(int id) {

        return usuarios.get(id);
    }
    public void mostrarLibros() {

        arbolLibros.inOrder();
    }

    public void mostrarHistorial() {

        historial.mostrar();
    }

    public void registrarPrestamo(int idPrestamo,
                                  int idUsuario,
                                  int codigoLibro,
                                  String fecha) {

        Usuario usuario = usuarios.get(idUsuario);

        Libro libro = arbolLibros.buscar(codigoLibro);

        if (usuario == null) {
            System.out.println("Usuario no encontrado.");
            return;
        }

        if (libro == null) {
            System.out.println("Libro no encontrado.");
            return;
        }

        if (!libro.isDisponible()) {

            colaEspera.enqueue(usuario);

            historial.push(
                    new Accion(
                            "Usuario agregado a cola de espera: "
                                    + usuario.getNombre()
                    )
            );

            System.out.println("Libro no disponible. Usuario agregado a la cola.");

            return;
        }

        Prestamo prestamo = new Prestamo(
                idPrestamo,
                usuario,
                libro,
                fecha
        );

        listaPrestamos.agregar(prestamo);

        libro.setDisponible(false);

        historial.push(
                new Accion(
                        "Prestamo registrado: "
                                + libro.getTitulo()
                                + " -> "
                                + usuario.getNombre()
                )
        );

        System.out.println("Prestamo registrado correctamente.");
    }

    public void registrarDevolucion(int idPrestamo) {

        Prestamo prestamo = listaPrestamos.buscar(idPrestamo);

        if (prestamo == null) {

            System.out.println("Prestamo no encontrado.");

            return;
        }

        Libro libro = prestamo.getLibro();

        libro.setDisponible(true);

        listaPrestamos.eliminar(idPrestamo);

        historial.push(
                new Accion(
                        "Devolucion registrada: "
                                + libro.getTitulo()
                )
        );

        if (!colaEspera.estaVacia()) {

            Usuario siguienteUsuario = colaEspera.dequeue();

            historial.push(
                    new Accion(
                            "Usuario atendido desde cola: "
                                    + siguienteUsuario.getNombre()
                    )
            );

            System.out.println(
                    "Siguiente usuario en espera: "
                            + siguienteUsuario.getNombre()
            );
        }

        System.out.println("Devolucion registrada correctamente.");
    }

    public void mostrarPrestamos() {

        listaPrestamos.mostrar();
    }
    public void mostrarColaEspera() {

        colaEspera.mostrar();
    }
    public void mostrarUsuarios() {

        if (usuarios.isEmpty()) {

            System.out.println("No hay usuarios registrados.");

            return;
        }

        for (Usuario usuario : usuarios.values()) {

            System.out.println(usuario);
        }
    }
    public void eliminarLibro(int codigo) {

        Libro libro = arbolLibros.buscar(codigo);

        if (libro == null) {

            System.out.println("Libro no encontrado.");

            return;
        }

        arbolLibros.eliminar(codigo);

        librosPorISBN.remove(libro.getIsbn());

        historial.push(
                new Accion(
                        "Libro eliminado: " + libro.getTitulo()
                )
        );

        System.out.println("Libro eliminado correctamente.");
    }
    public void mostrarLibrosInOrder() {

        arbolLibros.inOrder();
    }

    public void mostrarLibrosPreOrder() {
        arbolLibros.preOrder();
    }

    public void mostrarLibrosPostOrder() {
        arbolLibros.postOrder();
    }

    public void relacionarLibros(int codigo1, int codigo2) {

        int indice1 = grafoLibros.buscarIndicePorCodigo(codigo1);
        int indice2 = grafoLibros.buscarIndicePorCodigo(codigo2);

        if (indice1 == -1 || indice2 == -1) {

            System.out.println("Uno o ambos libros no existen.");

            return;
        }

        grafoLibros.relacionarLibros(indice1, indice2);

        historial.push(
                new Accion(
                        "Relacion creada entre libros "
                                + codigo1
                                + " y "
                                + codigo2
                )
        );

        System.out.println("Relacion creada correctamente.");
    }

    public void mostrarRecomendaciones(int codigo) {

        int indice = grafoLibros.buscarIndicePorCodigo(codigo);

        if (indice == -1) {

            System.out.println("Libro no encontrado.");

            return;
        }

        grafoLibros.mostrarRecomendaciones(indice);
    }

    public void mostrarMatrizRelaciones() {

        grafoLibros.mostrarRelaciones();
    }
}