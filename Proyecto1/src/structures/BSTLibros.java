package structures;
import model.Libro;
public class BSTLibros {

    private NodoLibro raiz;

    public BSTLibros() {
        this.raiz = null;
    }

    public void insertar(Libro libro) {
        raiz = insertarRecursivo(raiz, libro);
    }

    private NodoLibro insertarRecursivo(NodoLibro nodo, Libro libro) {

        if (nodo == null) {
            return new NodoLibro(libro);
        }

        if (libro.getCodigo() < nodo.getLibro().getCodigo()) {
            nodo.setIzquierdo(insertarRecursivo(nodo.getIzquierdo(), libro));
        } else if (libro.getCodigo() > nodo.getLibro().getCodigo()) {
            nodo.setDerecho(insertarRecursivo(nodo.getDerecho(), libro));
        }

        return nodo;
    }

    public Libro buscar(int codigo) {

        NodoLibro resultado = buscarRecursivo(raiz, codigo);

        if (resultado == null) {
            return null;
        }

        return resultado.getLibro();
    }

    private NodoLibro buscarRecursivo(NodoLibro nodo, int codigo) {

        if (nodo == null) {
            return null;
        }

        if (codigo == nodo.getLibro().getCodigo()) {
            return nodo;
        }

        if (codigo < nodo.getLibro().getCodigo()) {
            return buscarRecursivo(nodo.getIzquierdo(), codigo);
        }

        return buscarRecursivo(nodo.getDerecho(), codigo);
    }

    public void inOrder() {
        inOrderRecursivo(raiz);
    }

    private void inOrderRecursivo(NodoLibro nodo) {

        if (nodo != null) {

            inOrderRecursivo(nodo.getIzquierdo());

            System.out.println(nodo.getLibro());

            inOrderRecursivo(nodo.getDerecho());
        }
    }

    public void preOrder() {
        preOrderRecursivo(raiz);
    }

    private void preOrderRecursivo(NodoLibro nodo) {

        if (nodo != null) {

            System.out.println(nodo.getLibro());

            preOrderRecursivo(nodo.getIzquierdo());

            preOrderRecursivo(nodo.getDerecho());
        }
    }

    public void postOrder() {
        postOrderRecursivo(raiz);
    }

    private void postOrderRecursivo(NodoLibro nodo) {

        if (nodo != null) {

            postOrderRecursivo(nodo.getIzquierdo());

            postOrderRecursivo(nodo.getDerecho());

            System.out.println(nodo.getLibro());
        }
    }

    public void eliminar(int codigo) {
        raiz = eliminarRecursivo(raiz, codigo);
    }

    private NodoLibro eliminarRecursivo(NodoLibro nodo, int codigo) {

        if (nodo == null) {
            return null;
        }

        if (codigo < nodo.getLibro().getCodigo()) {

            nodo.setIzquierdo(
                    eliminarRecursivo(nodo.getIzquierdo(), codigo)
            );

        } else if (codigo > nodo.getLibro().getCodigo()) {

            nodo.setDerecho(
                    eliminarRecursivo(nodo.getDerecho(), codigo)
            );

        } else {

            if (nodo.getIzquierdo() == null) {
                return nodo.getDerecho();
            }

            if (nodo.getDerecho() == null) {
                return nodo.getIzquierdo();
            }

            NodoLibro sucesor = obtenerMinimo(nodo.getDerecho());

            nodo.setLibro(sucesor.getLibro());

            nodo.setDerecho(
                    eliminarRecursivo(
                            nodo.getDerecho(),
                            sucesor.getLibro().getCodigo()
                    )
            );
        }

        return nodo;
    }

    private NodoLibro obtenerMinimo(NodoLibro nodo) {

        while (nodo.getIzquierdo() != null) {
            nodo = nodo.getIzquierdo();
        }

        return nodo;
    }
}
