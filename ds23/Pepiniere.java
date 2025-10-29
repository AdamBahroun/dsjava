public class Pepiniere  {
    private Plante[] inventaire;
    private  final int MAX_PLANTES=1000;
    private int ndp=0;
    public Pepiniere(){
        inventaire=new Plante[MAX_PLANTES];
    }
    public void ajoutPlante(Plante p){
        if(ndp<MAX_PLANTES){
            inventaire[ndp]=p;
            ndp++;
        }
        else{
            System.out.println("Inventaire plein");
        }
    }
    public void afficherInventaire(){
        System.out.println("Inventaire de la pépinière\n");
        for(int i=0;i<ndp;i++){
            System.out.println("Plante #"+(i+1));
            if(inventaire[i] instanceof Fleur){
                Fleur fleur = (Fleur) inventaire[i];
                fleur.description();
                fleur.fleurir();
            }
            else if(inventaire[i] instanceof Arbre){
                Arbre arbre= (Arbre) inventaire[i];
                arbre.description();
            }
        }
    }
    public double totalAbsorptionTotaleCO2(){
        double total=0;
        for(int i=0;i<ndp;i++){
            if(inventaire[i] instanceof Arbre){
                total+=((Arbre)inventaire[i]).absorptionCO2();
            }
        }
        return total;
    }
    public int compterArbresCaducs(){
        int count=0;
        for(int i=0;i<ndp;i++){
            if(inventaire[i] instanceof Arbre){
                Arbre a=(Arbre)inventaire[i];
                if(a.getTypeFeuillage().equals("caduc")){
                    count++;
                }
            }
        }
       return count;
    }
}