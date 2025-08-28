import java.io.Serializable;

public final class Posicao implements Serializable {
    private static final long serialVersionUID = 1L;
    private final int x;
    private final int y;

    public Posicao(int x, int y) { this.x = x; this.y = y; }
    public int getX() { return x; }
    public int getY() { return y; }

    // equals() usando getClass() em vez de instanceof (evita instanceof)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Posicao p = (Posicao) o;
        return x == p.x && y == p.y;
    }

    @Override
    public int hashCode() {
        return 31 * x + y;
    }
}
