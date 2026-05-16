package Ejercicio2;

public class Estudiante {
    private String nombre;
    private int edad;
    private double promedio;

    public Estudiante(int edad, String nombre, double promedio) throws EdadInvalidaException{
        if (edad < 0 || edad > 120) {
            // tira la excepción si ocurre
            throw new EdadInvalidaException(edad);
        }

        this.edad = edad;
        this.nombre = nombre;
        this.promedio = promedio;
    }

    public void info() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Promedio: " + promedio);
        System.out.println("---------------------");
    }
}
