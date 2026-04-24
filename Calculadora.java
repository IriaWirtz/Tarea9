public class Calculadora {

    public static void main(String[] args) {

        double a = 10;
        double b = 5;

        Suma suma = new Suma();
        Resta resta = new Resta();
        Multiplicacion multiplicacion = new Multiplicacion();
        Division division = new Division();

        System.out.println("Suma: " + suma.calcular(a, b));
        System.out.println("Resta: " + resta.calcular(a, b));
        System.out.println("Multiplicación: " + multiplicacion.calcular(a, b));
        System.out.println("División: " + division.calcular(a, b));
    }
}