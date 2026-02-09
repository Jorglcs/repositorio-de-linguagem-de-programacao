package school.sptech;

import java.util.concurrent.ThreadLocalRandom;

public class Exemplo07{
    public static void main(String[] args) {

        //num aleatorio

        Integer numeroAleatorio = ThreadLocalRandom.current().nextInt(5, 10);
        System.out.println(numeroAleatorio);

        Double numeroQuebradoAleatorio = ThreadLocalRandom.current().nextDouble(10);
        System.out.println(numeroQuebradoAleatorio);

        Boolean booleanAleatorio = ThreadLocalRandom.current().nextBoolean();

    }
}