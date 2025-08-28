import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Carregar jogo salvo? (S/N): ");
        String resp = sc.nextLine().trim().toUpperCase();

        Jogo jogo;
        if ("S".equals(resp)) {
            jogo = Jogo.carregar("jogo_salvo.dat");
            if (jogo == null) {
                System.out.println("Não foi possível carregar. Iniciando novo jogo.");
                jogo = new Jogo();
            } else {
                System.out.println("Jogo carregado com sucesso!");
            }
        } else {
            jogo = new Jogo();
        }

        jogo.jogar(sc);
        sc.close();
    }
}
