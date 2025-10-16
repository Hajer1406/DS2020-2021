package ex2;

public class Jcc {
    private Film[] competition;
    private int annee;
    private final int NBFMAX=30;
    private int nbF=0;

    public Jcc(int taille,int annee) {
        competition=new Film[taille];
        this.annee=annee;
    }
    public void ajoutFilm(Film f) {
        if (nbF<competition.length) {
            competition[nbF]=f;
            nbF++;
        } else {
            System.out.println("La compétition est au complet");
        }
    }
    public void listeFilmsJCC() {
        System.out.println("Films en compétition pour les JCC "+annee+" :");
        for (int i=0;i<nbF;i++) {
            System.out.println("- "+competition[i]);
        }
    }
    public float totalVenteBilletsJCC() {
        float total=0;
        for (int i=0;i<nbF;i++) {
            total +=competition[i].totalVenteBillets();
        }
        return total;
    }
    public static void main(String[] args) {
        Jcc jcc2021=new Jcc(5,2021);
        Documentaire f1=new Documentaire("Le dernier refuge","Ousman","Mali",86,"La guerre civile");
        f1.setNbPlacesReservees(30);
        Film f2=new Film("Insurrection","Jilani Saadi","Tunisie",105);
        f2.setNbPlacesReservees(45);
        jcc2021.ajoutFilm(f1);
        jcc2021.ajoutFilm(f2);
        jcc2021.listeFilmsJCC();
        System.out.println("Calcul des ventes :");
        System.out.println("Film 1 : étudiants = 9");
        System.out.println("Film 2 : étudiants = 17");
        float total1=9*2+(30-9)*3;
        float total2=17*2+(45-17)*3;
        float total=total1+total2;
        System.out.println("Montant total des ventes de billets pour les JCC 2021 : "+total +" DT");
    }
}
