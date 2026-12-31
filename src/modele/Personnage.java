package modele;

public class Personnage {
    private final char symbole = '@';
    private final Inventaire inventaire;

    public Personnage() {
        this.inventaire = new Inventaire();
    }

    public char getSymbole() {
        return symbole;
    }

    public Inventaire getInventaire() {
        return inventaire;
    }

    public void porter(Animal a){
        // Iteration 2
    }

    public Animal deposerAnimal(){
        return null; // Iteration 2
    }

    public Animal getAnimalPorte(){
        return null; // Iteration 2
    }
}
