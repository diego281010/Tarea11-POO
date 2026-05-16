package Ejercicio1;
import java.util.Scanner;

public class Main {
    void main() {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Ingrese un número entero: ");
            String input = sc.nextLine();

            // cambia el input a un numero para poder hacer de forma correcta el try-catch
            int num = Integer.parseInt(input);

            int division = 100 / num;

            // si sale bien se muestra la siguiente linea
            System.out.println("Resultado: " + division);

        } catch (NumberFormatException e ) {
            System.out.println("Error: Cadena no puede ser convertida " + e.getMessage());
        } catch (ArithmeticException e ) {
            System.out.println("Error: División " + e.getMessage());
        } finally {
            // siempre se mostrará la linea
            System.out.println("Programa finalizado correctamente");
        }
    }
}
