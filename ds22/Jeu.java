public class Jeu{
    private Carte[] carte;
    private int nbCartes=0;
    private int tailleMax;
    public Jeu(int tailleMax){
        this.tailleMax = tailleMax;
        carte = new Carte[tailleMax];
        System.out.println("on change de main");
    }
    public void ajouter(Carte c){
         if (nbCartes < tailleMax) {
            carte[nbCartes] = c;
            nbCartes++;
        } else {
            System.out.println("Le jeu est plein !");
        }
    }
    public void jeu(){
        System.out.println("Je joue une carte...");
        System.out.println("La carte jouée est :");
        for(int i=0;i<nbCartes;i++){
        Carte carteJouee = carte[i];
        if (carteJouee instanceof Terrain) {
            System.out.println("Un terrain " + carteJouee.toString());
        } else if (carteJouee instanceof Creature) {
            System.out.println("une créature " + carteJouee.toString());
        } else if (carteJouee instanceof sortileges) {
            System.out.println("un sortilege " + carteJouee.toString());
        }
         for (int j = 0; j < nbCartes - 1; j++) {
            carte[j]=carte[j+1];
        }
        carte[nbCartes-1] =null;
        nbCartes--;
    }}
    public void afficher() {
        System.out.println("Là, j'ai en stock :");
        for (int i = 0; i < nbCartes; i++) {
            if (carte[i] != null) {
                if (carte[i] instanceof Terrain) {
                    System.out.println("Un terrain " + carte[i].toString());
                } else if (carte[i] instanceof Creature) {
                    System.out.println("une créature " + carte[i].toString());
                } else if (carte[i] instanceof sortileges) {
                    System.out.println("un sortilege " + carte[i].toString());
                }
            }
        }
    }
}