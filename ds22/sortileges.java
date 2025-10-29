public class sortileges extends Carte{
    private String nom;
    private String explication;
    public sortileges(int cout, String nom, String explication) {
        super(cout);
        this.nom = nom;
        this.explication = explication;
        System.out.println("Un sortilege de plus.");
    }
    public String toString(){
        return  nom;
    }
}