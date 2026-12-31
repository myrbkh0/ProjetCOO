package modele;

public abstract class Objet {
    private final char symbole;

    protected Objet(char s) {
        this.symbole = s;
    }

    public char getSymbole() {
        return symbole;
    }
}
