
package Voyage;

public class Voyage {

    private String refrence;
    private String vd;
    private String destination;
    private String dd;
    private float prix;

    public Voyage(String refrence, String vd, String destination, String dd, float prix) {
        this.refrence = refrence;
        this.vd = vd;
        this.destination = destination;
        this.dd = dd;
        this.prix = prix;
    }

    public String getRefrence() {
        return refrence;
    }

    public void setRefrence(String refrence) {
        this.refrence = refrence;
    }

    public String getVd() {
        return vd;
    }

    public void setVd(String vd) {
        this.vd = vd;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getDd() {
        return dd;
    }

    public void setDd(String dd) {
        this.dd = dd;
    }

    public float getPrix() {
        return prix;
    }

    public void setPrix(float prix) {
        this.prix = prix;
    }
}
