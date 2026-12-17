package modele;

public abstract class Nourriture {
    private final char symbole;
    protected Nourriture(char s){
        this.symbole = s;
    }

    public char getSymbole() {
        return symbole;
    }
}
