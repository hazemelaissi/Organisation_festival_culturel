
package Voyage;

public class VoyageAllerRetour extends Voyage implements Escale1 {

    private VoyageSimple Voyageretour;
    private Escale escale;

    public VoyageAllerRetour(String refrence, String vd, String destination,String dd, float prix, VoyageSimple Voyageretour, Escale escale) {

        super(refrence, vd, destination, dd, prix);
        this.Voyageretour = Voyageretour;
        this.escale = escale;
    }

    public VoyageSimple getVoyageretour() {
        return Voyageretour;
    }

    public void setVoyageretour(VoyageSimple voyageretour) {
        this.Voyageretour = voyageretour;
    }

    public Escale getEscale() {
        return escale;
    }

    public void setEscale(Escale escale) {
        this.escale = escale;
    }


    public void Escaleounon() {
        if (escale.isEscale()) {
            faireescale();
        } else {
            System.out.println("ce voyage aller-retour ne comporte pas d'escale.");
        }
    }

    public void faireescale() {
        System.out.println("voyage aller-retour avec escale.");
    }
}
