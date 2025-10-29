public class Fleur extends Plante{
    private String couleur;
    private int moisF;
    public void description(){
        System.out.println(super.toString()+" couleur:"+couleur+" moisF:"+moisF);
    }
    public Fleur(String nom, int hauteur, int age, double prix, String couleur, int moisF){
        super(nom, hauteur, age, prix);
        this.couleur=couleur;
        this.moisF=moisF;
    }
    public void fleurir(){
        if (moisF==4 ||moisF==5||moisF==6){
            System.out.println("elle est en fleurs");
        }
        else{
            System.out.println("elle n'est pas en fleurs");

        }
    }
    public String getCouleur(){
        return couleur;
    }
}