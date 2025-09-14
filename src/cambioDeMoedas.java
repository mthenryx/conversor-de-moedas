import java.util.Scanner;

public class cambioDeMoedas {

    String moedaOrigem ;
    String moedaDestino;
    double valorMoedaDestino;
    double resultadoCambio;

    public void obterDados() {

        Scanner leitor = new Scanner(System.in);

        System.out.println("Qual é a sua moeda de origem???");
        moedaOrigem = leitor.nextLine();

        System.out.println("Qual é a sua moeda de destino???");
        moedaDestino = leitor.nextLine();

        System.out.println("Qual o valor de 1 " + moedaDestino + " em " + moedaOrigem + "?");
        valorMoedaDestino = leitor.nextDouble();

        calcularCambio();

    }

    public void calcularCambio(){

        resultadoCambio = 1 / valorMoedaDestino ;

        exibirResultado();

    }

    public void exibirResultado(){

        String valorCoversaoComDoisDecimais = String.format("%.2f", resultadoCambio);
        System.out.println("**********************");
        System.out.println("1 " + moedaOrigem + " custa " + valorCoversaoComDoisDecimais + " em " + moedaDestino);
        System.out.println("**********************");

    }

}