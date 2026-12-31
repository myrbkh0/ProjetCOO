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
            case '(' -> new Banane();
            case 'C' -> new Champignon();
            case 'h' -> new ChampignonHallucinogene();
            default -> null;
        };
    }

    @Override
    public Animal creerAnimal(char symbole) {
        return switch (symbole) {
            case 'S' -> new Singe();
            default -> null;
        };
    }

    @Override
    public char[] getSymbolesDecor() {
        return new char[]{'T','r'};
    }

    @Override
    public char[] getSymbolesNourriture() {
        return new char[]{'(','C','h'};
    }

    @Override
    public char[] getSymbolesAnimal() {
        return new char[]{'S'};
    }
}
