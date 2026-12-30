
package Voyage;

public class Test {

    public static void main(String[] args) {

        Escale e1 = new Escale(true);
        Escale e2 = new Escale(false);

        VoyageSimple v1 = new VoyageSimple("V001", "Tunis", "Paris", "30/12/2026", 500, e1);

        VoyageSimple r = new VoyageSimple("V002", "Paris", "Tunis", "05/01/2027", 450, e2);

        VoyageAllerRetour v2 = new VoyageAllerRetour("V003", "Tunis", "Paris", "30/12/2026", 950, r, e1);

        System.out.println("Reference : " + v1.getRefrence());
        System.out.println("Ville depart : " + v1.getVd());
        System.out.println("Destination : " + v1.getDestination());
        System.out.println("Date depart : " + v1.getDd());
        System.out.println("Prix : " + v1.getPrix());

        v1.Escaleounon();
        System.out.println("Reference : " + v2.getRefrence());
        System.out.println("Destination : " + v2.getDestination());
        System.out.println("Prix : " + v2.getPrix());

        v2.Escaleounon();

        System.out.println("Reference : " + v2.getVoyageretour().getRefrence());
        System.out.println("Prix : " + v2.getVoyageretour().getPrix());

        v2.getVoyageretour().Escaleounon();
    }
}
