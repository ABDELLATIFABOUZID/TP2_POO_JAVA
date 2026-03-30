public class Rectangle {
    private double Longeur ;
    private  double Largeur ;



    public void setLongeur(double x ){
        this.Longeur = x;
    }

    public void setLargeur(double y){
        this.Largeur = y ;
    }

    public double getLongeur(){
        return this.Longeur;
    }

    public double getLargeur(){
        return this.Longeur;
    }

    public Rectangle(double x , double y){
        this.Longeur = x;
        this.Largeur = y ;

    }
    public double Perimetre(Rectangle a){
        return a.Largeur + a.Longeur ;
    }
    public double Aire(Rectangle a){
        return a.Longeur * a.Largeur;
    }
    public void EstCarre(Rectangle a){
        if(a.Largeur==a.Longeur){
            System.out.println("Est carre!!");
        }
    }
    public void AfficheRectangle(Rectangle a){
        System.out.println("Longeur:["+a.Longeur+"]-"+"Largeur:["+a.Largeur+"]-"+"Perimetre:["+a.Perimetre(a)+"]-"+"Air:["+a.Aire(a)+"]");
    }

}

