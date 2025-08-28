public class Armadilha extends ElementoTabuleiro {
    private static final long serialVersionUID = 1L;

    @Override
    public void aoEntrar(Jogo jogo, Jogador jogador) {
        jogador.addPontos(-2); // perde 2 pontos
    }

    @Override
    public String simbolo() {
        return "A";
    }
}
