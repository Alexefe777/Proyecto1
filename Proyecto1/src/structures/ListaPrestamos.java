package structures;
import model.Prestamo;
public class ListaPrestamos {
    private NodoPrestamo cabeza;

    public ListaPrestamos() {
        this.cabeza = null;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    public void agregar(Prestamo prestamo) {

        NodoPrestamo nuevo = new NodoPrestamo(prestamo);

        if (estaVacia()) {
            cabeza = nuevo;
            return;
        }

        NodoPrestamo actual = cabeza;

        while (actual.getSiguiente() != null) {
            actual = actual.getSiguiente();
        }

        actual.setSiguiente(nuevo);
    }

    public Prestamo buscar(int idPrestamo) {

        NodoPrestamo actual = cabeza;

        while (actual != null) {

            if (actual.getPrestamo().getIdPrestamo() == idPrestamo) {
                return actual.getPrestamo();
            }

            actual = actual.getSiguiente();
        }

        return null;
    }

    public boolean eliminar(int idPrestamo) {

        if (estaVacia()) {
            return false;
        }

        if (cabeza.getPrestamo().getIdPrestamo() == idPrestamo) {
            cabeza = cabeza.getSiguiente();
            return true;
        }

        NodoPrestamo actual = cabeza;

        while (actual.getSiguiente() != null) {

            if (actual.getSiguiente().getPrestamo().getIdPrestamo() == idPrestamo) {

                actual.setSiguiente(actual.getSiguiente().getSiguiente());

                return true;
            }

            actual = actual.getSiguiente();
        }

        return false;
    }

    public void mostrar() {

        if (estaVacia()) {
            System.out.println("No hay prestamos registrados.");
            return;
        }

        NodoPrestamo actual = cabeza;

        while (actual != null) {

            System.out.println(actual.getPrestamo());

            actual = actual.getSiguiente();
        }
    }
}
