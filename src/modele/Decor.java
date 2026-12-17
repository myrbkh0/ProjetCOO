package modele;

public abstract class Decor {
    private final char symbole;

    protected Decor(char s){
        this.symbole = s;
    }

    public char getSymbole() {
        return symbole;
    }
}
