package Ejercicio4;

public class Conversor {
    double convertir(String monedaOrigen, String monedaDestino, double cantidad) throws MonedaNoSoportadaException {

        double tasa = 0;

        // revisa que sean compatible las conversiones
        if (monedaOrigen.equals("USD") && monedaDestino.equals("EUR")) {
            tasa = 0.92;
        } else if (monedaOrigen.equals("EUR") && monedaDestino.equals("USD")) {
            tasa = 1.09;
        } else {
            throw new MonedaNoSoportadaException("No hay conversión soportada.");
        }

        return cantidad * tasa;
    }
}
