package structures;
import model.Usuario;
public class ColaEspera {
    private NodoUsuario frente;
    private NodoUsuario fin;

    public ColaEspera() {
        this.frente = null;
        this.fin = null;
    }

    public boolean estaVacia() {
        return frente == null;
    }

    public void enqueue(Usuario usuario) {

        NodoUsuario nuevo = new NodoUsuario(usuario);

        if (estaVacia()) {
            frente = nuevo;
            fin = nuevo;
            return;
        }

        fin.setSiguiente(nuevo);
        fin = nuevo;
    }

    public Usuario dequeue() {

        if (estaVacia()) {
            return null;
        }

        Usuario usuario = frente.getUsuario();

        frente = frente.getSiguiente();

        if (frente == null) {
            fin = null;
        }

        return usuario;
    }

    public Usuario peek() {

        if (estaVacia()) {
            return null;
        }

        return frente.getUsuario();
    }

    public void mostrar() {

        if (estaVacia()) {
            System.out.println("La cola está vacía.");
            return;
        }

        NodoUsuario actual = frente;

        while (actual != null) {

            System.out.println(actual.getUsuario());

            actual = actual.getSiguiente();
        }
    }
}
