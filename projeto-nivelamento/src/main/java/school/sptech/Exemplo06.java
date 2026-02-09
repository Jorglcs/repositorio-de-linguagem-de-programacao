package school.sptech;

public class Exemplo06{
    public static void main(String[] args) {
        // Interpolaçao

        String nome = "Jorge";
        Double peso = 99.7;
        Float altura = 1.7f;
        Boolean temMoto = false;
        Integer idade = 19;

        // String mensagem = String.format(("Meu nome e %s, tenho %d anos, %.2f de altura e %f peso"),nome,idade,altura,peso);


        // ou

        String mensagem = ("Meu nome e %s, tenho %d anos, %.2f de altura e %.2f peso").formatted(nome,idade,altura,peso);

        System.out.println(mensagem);

        String texto = """
                a
                b
                c
                d
                e
                
                """;
        System.out.println(texto);
    }
}