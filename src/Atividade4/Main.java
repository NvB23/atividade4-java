package Atividade4;

public class Main {
    public static int somar(int num1, int num2) {
        return num1 + num2;
    }

    public static int subtrair(int num1, int num2) {
        return num1 + num2;
    }

    public static int multiplicar(int num1, int num2) {
        return num1 * num2;
    }

    public static int dividir(int num1, int num2) {
        return num1 / num2;
    }

    public static double exponenciar(double num1, double num2) {
        return (int) Math.pow(num1, num2);
    }

    public static void main(String[] args) {
        int num1 = Integer.parseInt(args[0]);
        String operacao = args[1];
        int num2 = Integer.parseInt(args[2]);

        switch (operacao) {
            case "+" -> System.out.printf("O resultado da soma foi: %d", somar(num1, num2));
            case "-" -> System.out.printf("O resultado da subtração foi: %d", subtrair(num1, num2));
            case "x" -> System.out.printf("O resultado da multiplicação foi: %d", multiplicar(num1, num2));
            case ":" -> System.out.printf("O resultado da divisão foi: %d", dividir(num1, num2));
            case "^" -> System.out.printf("O resultado da exponenciação foi: %f", exponenciar(num1, num2));
        }
    }
}
