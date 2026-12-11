package cl.brayan.examen_brayan_vasquez;

import java.io.Serializable;

public class Producto implements Serializable {
    private String nombre;
    private String categoria;
    private String imagen;
    private long precio;
    private boolean oferta;

    public Producto() {

    }

    public Producto(String nombre, String categoria, String imagen, long precio, boolean oferta) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.imagen = imagen;
        this.precio = precio;
        this.oferta = oferta;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getCategoria() {
        return categoria;
    }
    public void  setCategoria(String categoria) {
        this.categoria = categoria;
    }
    public String getImagen() {
        return imagen;
    }
    public void setImagen(String imagen) {
        this.imagen = imagen;
    }
    public long getPrecio() {
        return precio;
    }
    public void setPrecio(long precio) {
        this.precio = precio;
    }
    public boolean isOferta() {
        return oferta;
    }
    public void setOferta(boolean oferta) {
        this.oferta = oferta;
    }
}
