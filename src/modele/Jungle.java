package modele;

public class Jungle extends Theme {
    private static Jungle instance;

    private Jungle() {
        super("Jungle");
    }

    public static Jungle getInstance(){
        if (instance == null) instance = new Jungle();
        return instance;
    }

    @Override
    public Decor creerDecor(char symbole) {
        return switch (symbole) {
            case 'T' -> new Cocotier();
            case 'r' -> new PetitRocher();
            default -> null;
        };
    }

    @Override
    public Nourriture creerNourriture(char symbole) {
        return switch (symbole) {
            case 'b' -> new Banane();
            case 'C' -> new Champignon();
            default -> null;
        };
    }

    @Override
    public Animal creerAnimal() {
        return new Singe();
    }
}
