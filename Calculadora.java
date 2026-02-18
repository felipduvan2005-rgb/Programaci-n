import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese primer número:");
        double a = sc.nextDouble();

        System.out.println("Ingrese segundo número:");
        double b = sc.nextDouble();

        System.out.println("Operación (+ - * /):");
        char op = sc.next().charAt(0);

        switch(op) {
            case '+': System.out.println("Resultado: " + (a + b)); break;
            case '-': System.out.println("Resultado: " + (a - b)); break;
            case '*': System.out.println("Resultado: " + (a * b)); break;
            case '/': System.out.println("Resultado: " + (a / b)); break;
            default: System.out.println("Operación inválida");
        }
    }
}
