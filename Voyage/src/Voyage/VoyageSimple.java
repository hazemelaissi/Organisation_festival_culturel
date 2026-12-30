
package Voyage;

public class VoyageSimple extends Voyage implements Escale1 {

    private Escale escale;

    public VoyageSimple(String refrence, String vd, String destination,
            String dd, float prix, Escale escale) {

        super(refrence, vd, destination, dd, prix);
        this.escale = escale;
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
            System.out.println("ce voyage ne comporte pas d'escale.");
        }
    }

    public void faireescale() {
        System.out.println("Voyage simple avec escale.");
    }
}
