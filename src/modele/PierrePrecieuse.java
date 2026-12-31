package modele;

public class PierrePrecieuse extends Objet {
    private final int nbTours;

    public PierrePrecieuse(int nbTours) {
        super((nbTours == 2) ? '2' : '3');
        this.nbTours = nbTours;
    }

    public int getNbTours() {
        return nbTours;
    }
}
