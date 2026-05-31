package model;

public class Prestamo {
    private int idPrestamo;
    private Usuario usuario;
    private Libro libro;
    private String fecha;

    public Prestamo() {
    }

    public Prestamo(int idPrestamo, Usuario usuario, Libro libro, String fecha) {
        this.idPrestamo = idPrestamo;
        this.usuario = usuario;
        this.libro = libro;
        this.fecha = fecha;
    }

    public int getIdPrestamo() {
        return idPrestamo;
    }

    public void setIdPrestamo(int idPrestamo) {
        this.idPrestamo = idPrestamo;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    @Override
    public String toString() {
        return "Prestamo ID: " + idPrestamo +
                ", Usuario: " + usuario.getNombre() +
                ", Libro: " + libro.getTitulo() +
                ", Fecha: " + fecha;
    }
}
