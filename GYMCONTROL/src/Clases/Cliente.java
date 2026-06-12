package Clases;

public class Cliente extends Persona implements MostrarInfo {

    private int codigo;
    private Membresia membresia;

    public Cliente(int codigo, String nombre, String ci, String telefono, Membresia membresia) {
        super(nombre, ci, telefono);
        this.codigo = codigo;
        this.membresia = membresia;
    }

    public int getCodigo() {
        return codigo;
    }

    public Membresia getMembresia() {
        return membresia;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Cliente: " + nombre);
    }

    @Override
    public String toString() {
        return codigo + "," +
               nombre + "," +
               ci + "," +
               telefono + "," +
               membresia.getTipo() + "," +
               membresia.getFechaInicio() + "," +
               membresia.getFechaFin();
    }
    }

 
