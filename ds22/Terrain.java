public class Terrain extends Carte {
    private char couleur;

    public Terrain(char couleur) {
        super(0);
        this.couleur = couleur;
        System.out.println("Un nouveau terrain.");
    }
    public String toString() {
        String couleurStr = "";
        switch(couleur) {
            case 'B': couleurStr = "Blanc"; break;
            case 'b': couleurStr = "Bleu"; break;
            case 'n': couleurStr = "Noir"; break;
            case 'r': couleurStr = "Rouge"; break;
            case 'v': couleurStr = "Vert"; break;
        }
        return  couleurStr;
    }
    public char getCouleur() {
        return couleur;
    }
}