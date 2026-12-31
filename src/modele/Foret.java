package modele;

public class Foret extends Theme {
    private static Foret instance;

    private Foret() {
        super("Forêt");
    }

    public static Foret getInstance(){
        if (instance == null) instance = new Foret();
        return instance;
    }

    @Override
    public Decor creerDecor(char symbole) {
        return switch (symbole) {
            case 'A' -> new Arbre();
            case 'B' -> new Buisson();
            default -> null;
        };
    }

    @Override
    public Nourriture creerNourriture(char symbole) {
        return switch (symbole) {
            case 'G' -> new Gland();
            case 'C' -> new Champignon();
            case 'M' -> new ChampignonVeneneux();
            default -> null;
        };
    }

    @Override
    public Animal creerAnimal(char symbole) {
        return switch (symbole) {
            case 'E' -> new Ecureuil();
            default -> null;
        };
    }

    @Override
    public char[] getSymbolesDecor() {
        return new char[]{'A','B'};
    }

    @Override
    public char[] getSymbolesNourriture() {
        return new char[]{'C','G','M'};
    }

    @Override
    public char[] getSymbolesAnimal() {
        return new char[]{'E'};
    }
}
