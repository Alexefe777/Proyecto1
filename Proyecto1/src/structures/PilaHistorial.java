package structures;
import model.Accion;
public class PilaHistorial {
    private NodoAccion cima;

    public PilaHistorial() {
        this.cima = null;
    }

    public boolean estaVacia() {
        return cima == null;
    }

    public void push(Accion accion) {

        NodoAccion nuevo = new NodoAccion(accion);

        nuevo.setSiguiente(cima);

        cima = nuevo;
    }

    public Accion pop() {

        if (estaVacia()) {
            return null;
        }

        Accion accion = cima.getAccion();

        cima = cima.getSiguiente();

        return accion;
    }

    public Accion peek() {

        if (estaVacia()) {
            return null;
        }

        return cima.getAccion();
    }

    public void mostrar() {

        if (estaVacia()) {
            System.out.println("No hay acciones registradas.");
            return;
        }

        NodoAccion actual = cima;

        while (actual != null) {

            System.out.println(actual.getAccion());

            actual = actual.getSiguiente();
        }
    }
}
