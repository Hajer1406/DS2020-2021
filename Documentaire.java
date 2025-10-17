package ex2;

public class Documentaire extends Film {
	protected String sujet;
    protected static float tarif=2f;

    public Documentaire(String titre,String r,String pays,int d,String sujet) {
        super(titre,r,pays,d);
        this.sujet=sujet;
    }
    public String toString() {
        return super.toString()+" - Sujet : "+sujet;
    }
    public float totalVenteBillets() {
        return getNbPlacesReservees()*tarif;
    }
}