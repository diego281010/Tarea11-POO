package Ejercicio2;

public class EdadInvalidaException extends Exception{
    private int edadIngresada;

    public EdadInvalidaException(int edadIngresada) {
        // Mensaje personalizado
        super("Error: la edad ingresada ("+ edadIngresada + ") no es válida (0-120).");
        this.edadIngresada = edadIngresada;
    }

    public int getEdadIngresada() {
        return edadIngresada;
    }
}
