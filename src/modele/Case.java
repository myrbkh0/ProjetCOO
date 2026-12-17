package modele;

public class Case {
    private int positionX;
    private int positionY;
    private Decor decor = null;
    private Personnage personnage = null;
    private Nourriture nourriture = null;
    private Animal animal = null;
    
    public Case(int ligne, int colonne){
        this.positionX = ligne;
        this.positionY = colonne;
    }

    public int getPositionX() {
        return positionX;
    }

    public int getPositionY() {
        return positionY;
    }

    public Decor getDecor() {
        return decor;
    }

    public void setDecor(Decor decor) {
        this.decor = decor;
    }

    public Nourriture getNourriture() {
        return nourriture;
    }

    public void setNourriture(Nourriture nourriture) {
        this.nourriture = nourriture;
    }

    public Personnage getPersonnage() {
        return personnage;
    }

    public void setPersonnage(Personnage personnage) {
        this.personnage = personnage;
    }

    public Animal getAnimal() {
        return animal;
    }

    public void setAnimal(Animal animal) {
        this.animal = animal;
    }

    public boolean estLibre(){
        return nourriture == null && personnage == null && animal == null && decor == null;
    }
}
