package Ejercicio2;
public class Main {
    public static void main(String[] args) throws EdadInvalidaException {
        try {
            Estudiante e1 = new Estudiante(20, "Jaime", 25);
            e1.info();

            Estudiante e2 = new Estudiante(25, "Julian", 35);
            e2.info();

            Estudiante e3 = new Estudiante(-20, "Jose", 38);
            e3.info();
        } catch (EdadInvalidaException e) {
            System.out.println(e.getMessage());
        }
    }
}
