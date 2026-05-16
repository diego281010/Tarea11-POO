package Ejercicio4;
import java.util.Scanner;

public class Main {
    void main() {
        Scanner sc = new Scanner(System.in);
        Conversor conv = new Conversor();
        try {
            System.out.println("Ingrese moneda origen (USD/EUR): ");
            String origen = sc.nextLine();

            System.out.println("Ingrese moneda destino (USD/EUR): ");
            String destino = sc.nextLine();

            System.out.println("Ingrese la cantidad a convertir: ");
            String cantidadStr = sc.nextLine();

            double cantidad = Double.parseDouble(cantidadStr);

            double resultado = conv.convertir(origen, destino, cantidad);

            System.out.println("Resultado: " + String.format("%.2f", resultado) + " " + destino);
        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar un número válido.");
        } catch (MonedaNoSoportadaException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
