import java.io.*;
import java.util.*;

public class Jogo implements Serializable {
    private static final long serialVersionUID = 1L;

    private static final int TAM = 6;
    private static final int QTD_TESOUROS = 3;
    private static final int QTD_ARMADILHAS = 3;
    private static final int MOV_INICIAIS = 10;
    private static final String ARQ_PADRAO = "jogo_salvo.dat";

    private ElementoTabuleiro[][] tabuleiro;
    private Jogador jogador;
    private int tesourosRestantes;
    private int movimentosRestantes;
    private Set<Posicao> visitadas;

    public Jogo() {
        this.tabuleiro = new ElementoTabuleiro[TAM][TAM];
        this.jogador = new Jogador();
        this.tesourosRestantes = QTD_TESOUROS;
        this.movimentosRestantes = MOV_INICIAIS;
        this.visitadas = new HashSet<>();
        inicializarTabuleiro();
        visitadas.add(new Posicao(jogador.getX(), jogador.getY())); // marca início como visitado
    }

    private void inicializarTabuleiro() {
        for (int i = 0; i < TAM; i++)
            for (int j = 0; j < TAM; j++)
                tabuleiro[i][j] = new Vazio();

        Random rand = new Random();
        Set<Posicao> usados = new HashSet<>();
        usados.add(new Posicao(jogador.getX(), jogador.getY())); // não colocar nada na posição inicial

        int colocados = 0;
        while (colocados < QTD_TESOUROS) {
            int x = rand.nextInt(TAM);
            int y = rand.nextInt(TAM);
            Posicao p = new Posicao(x, y);
            if (!usados.contains(p)) {
                tabuleiro[x][y] = new Tesouro();
                usados.add(p);
                colocados++;
            }
        }

        colocados = 0;
        while (colocados < QTD_ARMADILHAS) {
            int x = rand.nextInt(TAM);
            int y = rand.nextInt(TAM);
            Posicao p = new Posicao(x, y);
            if (!usados.contains(p)) {
                tabuleiro[x][y] = new Armadilha();
                usados.add(p);
                colocados++;
            }
        }
    }

    public void jogar(Scanner sc) {
        while (movimentosRestantes > 0 && tesourosRestantes > 0) {
            exibirTabuleiro();
            System.out.println("Movimentos restantes: " + movimentosRestantes);
            System.out.println("Tesouros restantes: " + tesourosRestantes);
            System.out.println("Pontos: " + jogador.getPontos());
            System.out.print("Movimento (W/A/S/D) ou Salvar (X): ");

            String token = sc.next();
            if (token == null || token.isEmpty()) continue;
            char c = Character.toUpperCase(token.charAt(0));

            if (c == 'X') {
                salvar(ARQ_PADRAO);
                System.out.println("Jogo salvo em \"" + ARQ_PADRAO + "\".");
                return;
            }

            jogador.mover(c, TAM);
            Posicao p = new Posicao(jogador.getX(), jogador.getY());

            if (!visitadas.contains(p)) {
                // polimorfismo: não precisamos saber o tipo; cada elemento trata seu efeito
                tabuleiro[jogador.getX()][jogador.getY()].aoEntrar(this, jogador);
                visitadas.add(p);
            }

            movimentosRestantes--;
        }

        exibirResultadoFinal();
    }

    private void exibirTabuleiro() {
        System.out.println("\nTabuleiro:");
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                Posicao p = new Posicao(i, j);
                boolean ehJogador = (i == jogador.getX() && j == jogador.getY());

                if (ehJogador) {
                    System.out.print("J");
                } else if (visitadas.contains(p)) {
                    System.out.print(tabuleiro[i][j].simbolo() + " ");
                } else {
                    System.out.print("❓ ");
                }
            }
            System.out.println();
        }
    }

    private void exibirResultadoFinal() {
        System.out.println("\n=== FIM DE JOGO ===");
        System.out.println("Pontuação final: " + jogador.getPontos());
        System.out.println("Tesouros encontrados: " + (QTD_TESOUROS - tesourosRestantes));
        exibirTabuleiro();
    }

    // Persistência
    public void salvar(String caminho) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(caminho))) {
            oos.writeObject(this);
        } catch (IOException e) {
            System.out.println("Erro ao salvar: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static Jogo carregar(String caminho) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(caminho))) {
            return (Jogo) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Erro ao carregar: " + e.getMessage());
            return null;
        }
    }

    // usado por Tesouro. Mantém encapsulamento do estado do jogo.
    public void decrementarTesourosRestantes() {
        if (tesourosRestantes > 0) tesourosRestantes--;
    }
}
