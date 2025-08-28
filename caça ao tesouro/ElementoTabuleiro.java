import java.io.Serializable;

public abstract class ElementoTabuleiro implements Serializable {
    private static final long serialVersionUID = 1L;

    // Cada subtipo aplica seu próprio efeito quando o jogador entra na casa.
    public abstract void aoEntrar(Jogo jogo, Jogador jogador);

    // Símbolo mostrado quando a casa foi revelada.
    public abstract String simbolo();
}

