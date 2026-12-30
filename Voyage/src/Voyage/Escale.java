
package Voyage;

public class Escale {

    private boolean escale;

    public Escale(boolean escale) {
        this.escale = escale;
    }

    public boolean isEscale() {
        return escale;
    }

    public void setEscale(boolean escale) {
        this.escale = escale;
    }

    public void Escaleounon() {
        if (escale) {
            faireescale();
        }
    }

    public void faireescale() {
        System.out.println("Ce voyage comporte une escale.");
    }
}
