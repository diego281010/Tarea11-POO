package Ejercicio3;

public class Main {
    void main() {
        byte b = 10;
        short s =b;
        int i = s;
        long l = i;
        float f = l;
        double d = f;

        System.out.println("Byte: " + b);
        System.out.println("Short: " + s);
        System.out.println("Int: " + i);
        System.out.println("Long: " + l);
        System.out.println("Float: " + f);
        System.out.println("Double: " + d);

        double valor = 45.89;
        float valorF = (float) valor;
        int valorI = (int) valor;
        short valorS = (short) valor;
        byte valorB = (byte) valor;

        System.out.println("Original: " + valor);
        System.out.println("Float: " + valorF);
        System.out.println("Int: " + valorI);
        System.out.println("Short: " + valorS);
        System.out.println("Byte: " + valorB);

        System.out.println("Información perdida\n double -> float : nada ");
        System.out.println("double -> int : parte decimal ");
        System.out.println("double -> short : parte decimal ");
        System.out.println("double -> byte : parte decimal, si es más grande pierde información");

        String textoInt = "2024";
        String textoDouble = "98.6";
        String textoBool = "false";

        int numero = Integer.parseInt(textoInt);
        double decimal = Double.parseDouble(textoDouble);
        boolean valorBool = Boolean.parseBoolean(textoBool);

        System.out.println("int: " + numero);
        System.out.println("double: " + decimal);
        System.out.println("boolean: " + valorBool);

        String str1 = String.valueOf(numero);
        String str2 = "" + decimal;
        String str3 = Boolean.toString(valorBool);

        Perro pe = new Perro();

        Animal animal = pe;

        animal.hacerSonido();

        if (animal instanceof Perro) {
            Perro perro = (Perro) animal;

            perro.ladrar();
        }
    }
}
