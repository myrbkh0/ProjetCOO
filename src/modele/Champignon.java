package modele;

public class Champignon extends Nourriture {
    public Champignon() {
        super('C');
    }

    protected Champignon(char s) {
        super(s);
    }
}