public class Arbre  extends Plante{
    private String type_Feuillage;
    private final double  AbsorMoyenne=22;
    public Arbre(String nom, int hauteur, int age, double prix, String type_Feuillage){
        super(nom, hauteur, age, prix);
        this.type_Feuillage=type_Feuillage;
    }
    public void description(){
        System.out.println(super.toString()+" type_Feuillage:"+type_Feuillage+" AbsorMoyenne:"+AbsorMoyenne);
    }
    public double absorptionCO2(){
        if(hauteur<=50){
            return AbsorMoyenne;
        }
        else{
            return AbsorMoyenne+3;
        }
    }
     public String getTypeFeuillage() {
        return type_Feuillage;
    }
}