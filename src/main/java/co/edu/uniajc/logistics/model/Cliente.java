
package co.edu.uniajc.logistics.model;

public class Cliente {

    private final String nombre;
    private final boolean tieneHistorialPedidos;

    public Cliente(String nombre, boolean tieneHistorialPedidos) {
        this.nombre = nombre;
        this.tieneHistorialPedidos = tieneHistorialPedidos;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean tieneHistorialPedidos() {
        return tieneHistorialPedidos;
    }
}
