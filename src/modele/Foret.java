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
            default -> null;
        };
    }

    @Override
    public Animal creerAnimal() {
        return new Ecureuil();
    }
}
