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
