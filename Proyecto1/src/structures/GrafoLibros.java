package structures;
import model.Libro;
public class GrafoLibros {
    private Libro[] libros;
    private int[][] matriz;
    private int cantidad;

    public GrafoLibros(int capacidad) {

        libros = new Libro[capacidad];
        matriz = new int[capacidad][capacidad];
        cantidad = 0;
    }

    public boolean agregarLibro(Libro libro) {

        if (cantidad >= libros.length) {
            return false;
        }

        libros[cantidad] = libro;
        cantidad++;

        return true;
    }

    public void relacionarLibros(int indice1, int indice2) {

        if (indice1 >= cantidad || indice2 >= cantidad) {
            return;
        }

        matriz[indice1][indice2] = 1;
        matriz[indice2][indice1] = 1;
    }

    public void mostrarRelaciones() {

        System.out.println("Matriz de Adyacencia:");

        for (int i = 0; i < cantidad; i++) {

            for (int j = 0; j < cantidad; j++) {

                System.out.print(matriz[i][j] + " ");
            }

            System.out.println();
        }
    }

    public void mostrarRecomendaciones(int indice) {

        if (indice >= cantidad) {
            return;
        }

        System.out.println("Libro seleccionado:");
        System.out.println(libros[indice]);

        System.out.println("Libros relacionados:");

        boolean encontrado = false;

        for (int i = 0; i < cantidad; i++) {

            if (matriz[indice][i] == 1) {

                System.out.println(libros[i]);

                encontrado = true;
            }
        }

        if (!encontrado) {

            System.out.println("No existen recomendaciones.");
        }
    }

    public int buscarIndicePorCodigo(int codigo) {

        for (int i = 0; i < cantidad; i++) {

            if (libros[i].getCodigo() == codigo) {
                return i;
            }
        }

        return -1;
    }
}
