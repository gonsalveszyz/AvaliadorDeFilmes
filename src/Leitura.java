import java.util.Scanner;

public class Leitura {
    public static void main(String[] args){
        Scanner leitura = new Scanner(System.in);

            System.out.println("Digite seu filme favorito");
        String filme = leitura.nextLine();
            System.out.println(filme);
        String aplauso = ("Parabens pela escolha e um otimo filme!");
            System.out.println(aplauso);
            System.out.println("Qual o ano de lancamento? ");
        int anoDeLancamento = leitura.nextInt();
            System.out.println( filme + " foi um sucesso neste ano");
            System.out.println("Diga sua nota para o filme ");
        double avaliacao = leitura.nextDouble();
            System.out.println("sua nota para p filme " + filme +"foi de " + avaliacao);
    }
}