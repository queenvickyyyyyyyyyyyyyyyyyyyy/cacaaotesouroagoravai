import java.io.Serializable;

public class Jogador implements Serializable {
    private static final long serialVersionUID = 1L;

    private int x;
    private int y;
    private int pontos;

    public Jogador() {
        this.x = 0;
        this.y = 0;
        this.pontos = 0;
    }

    // mover recebendo limite (max) para não acessar fora do tabuleiro
    public void mover(char direcao, int max) {
        switch (direcao) {
            case 'W': if (x > 0)         x--; break;
            case 'S': if (x < max - 1)   x++; break;
            case 'A': if (y > 0)         y--; break;
            case 'D': if (y < max - 1)   y++; break;
            default: break;
        }
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getPontos() { return pontos; }
    public void addPontos(int delta) { pontos += delta; }
}
