package school.sptech;

public class Exemplo05{
    public static void main(String[] args) {
        //Operaçoes matematicas
        // +, -, /, *, **, %
        Integer numero01 = 10;
        Integer numero02 = 5;

        System.out.println("Soma: " + (numero01+numero02));
        System.out.println("Subtracao: " + (numero01 = numero02));
        System.out.println("Multiplicaçao: " + (numero01 * numero02));
        System.out.println("Divisao: " + (numero01 / numero02));
        System.out.println("Resto: " + (numero01%numero02));

        // Potenciacao = Math.pow (expoente, base)
        System.out.println("Potenciacao: " + (Math.pow(numero01,numero02)));

        Integer numeroA = 5;
        Integer numeroB = 10;

        System.out.println("Divisao: " + (Double.valueOf(numeroA) / numeroB));

    }
}