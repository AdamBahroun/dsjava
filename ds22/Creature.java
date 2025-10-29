public class Creature extends Carte{
    private String nom;
    private int npd;
    private int npdv;
    public Creature(String nom, int cout, int npd, int npdv) {
        super(cout);
        this.nom = nom;
        this.npd = npd;
        this.npdv = npdv;
         System.out.println("Une nouvelle creature.");
    }
    public String toString() {
        return  nom  +""+ npd + "/" + npdv;
    }

}