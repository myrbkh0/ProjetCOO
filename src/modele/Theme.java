package modele;

public abstract class Theme {
    private final String nom;

    protected Theme(String nom) {
        this.nom = nom;
    }

    public abstract Decor creerDecor(char symbole);
    public abstract Nourriture creerNourriture(char symbole);
    public abstract Animal creerAnimal(char symbole);
    public abstract char[] getSymbolesDecor();
    public abstract char[] getSymbolesNourriture();
    public abstract char[] getSymbolesAnimal();
}
