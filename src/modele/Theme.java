package modele;

public abstract class Theme {
    private String nom;

    protected Theme(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    public abstract Decor creerDecor(char symbole);
    public abstract Nourriture creerNourriture(char symbole);
    public abstract Animal creerAnimal();
}
