public class Carte {
    protected int cout;

    public Carte(int cout) {
        this.cout = cout;
    }

    public String toString() {
        return "Coût: " + cout;
    }

    public int getCout() {
        return cout;
    }
}