public class Vazio extends ElementoTabuleiro {
    private static final long serialVersionUID = 1L;

    @Override
    public void aoEntrar(Jogo jogo, Jogador jogador) {
        // sem efeito
    }

    @Override
    public String simbolo() {
        return ".";
    }
}

