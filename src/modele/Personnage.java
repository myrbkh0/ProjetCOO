package modele;

public class Personnage {
    private final char symbole = '@';
    private final Inventaire inventaire;
    private Animal animalPorte;

    public Personnage() {
        this.inventaire = new Inventaire();
    }

    public char getSymbole() {
        return symbole;
    }

    public Inventaire getInventaire() {
        return inventaire;
    }

    public void porter(Animal a) {
        this.animalPorte = a;
    }

    public Animal deposerAnimal() {
        Animal a = animalPorte;
        animalPorte = null;
        return a;
    }

    public Animal getAnimalPorte() {
        return animalPorte;
    }
}
