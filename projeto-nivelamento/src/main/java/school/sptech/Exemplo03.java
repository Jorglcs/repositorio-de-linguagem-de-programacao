package school.sptech;

public class Exemplo03{

    public static void main(String[] args) {

        // nao pode usar "==" em variaveis de tipo wrapper

        String nomeA = new String("Jorge");
        String nomeB = new String("Jorge");
        String nomeBanco = "oi";
        String nomeProcurado = "tchau";

        if (nomeA.equals(nomeB) ){
            System.out.println("Sao iguais");
        }else {
            System.out.println("Sao diferentes");
        }

        if (nomeBanco.equals(nomeProcurado)){
            System.out.println("achoooooooooooooou");

        }else{
            System.out.println("nao achou");
        }


    }
}