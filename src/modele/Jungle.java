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
        return null;
    }

    @Override
    public Nourriture creerNourriture(char symbole) {
        return null;
    }

    @Override
    public Animal creerAnimal() {
        return null;
    }
}
