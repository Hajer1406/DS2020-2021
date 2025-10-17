package ex2;

import java.util.Scanner;

public class Film {
	protected String titre;
	protected String realisateur;
	protected String pays;
	protected int duree;
	protected int nbPlacesReservees;

    public Film(String titre,String r,String pays,int d) {
        this.titre=titre;
        this.realisateur=r;
        this.pays=pays;
        this.duree=d;
    }
    public int getNbPlacesReservees() {
        return nbPlacesReservees;
    }
    public void setNbPlacesReservees(int nbPlacesReservees) {
        this.nbPlacesReservees=nbPlacesReservees;
    }
    public String toString() {
        return titre+" de "+realisateur+" (" + pays + ") – "+duree+"min.";
    }

    public float totalVenteBillets() {
    	Scanner sc=new Scanner(System.in);
        System.out.print("Nombre de billets étudiants pour le film "+titre+" (<= "+nbPlacesReservees+"): ");
        int nbEtudiants=sc.nextInt();
        if (nbEtudiants>nbPlacesReservees)
        	nbEtudiants=nbPlacesReservees;
        int nbPublic=nbPlacesReservees-nbEtudiants;
        sc.close();
        return nbEtudiants*2f+nbPublic*3f;
    }
}

/*---------------------------------Eercice 1---------------------------------
1°/
b)
2°/
b)
c)
3°/
d)
*/