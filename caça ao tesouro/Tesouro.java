public class Tesouro extends ElementoTabuleiro {
    private static final long serialVersionUID = 1L;

    @Override
    public void aoEntrar(Jogo jogo, Jogador jogador) {
        jogador.addPontos(3);          // ganha 3 pontos
        jogo.decrementarTesourosRestantes(); // avisa o jogo que um tesouro foi achado
    }

    @Override
    public String simbolo() {
        return "T";
    }
}

