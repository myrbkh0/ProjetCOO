package modele;

public class Case {
    private int positionX;
    private int positionY;
    private Decor decor = null;
    private Personnage personnage = null;
    private Objet objet = null;
    private Animal animal = null;
    private Predateur predateur = null;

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

    public Objet getObjet() {
        return objet;
    }

    public void setObjet(Objet objet) {
        this.objet = objet;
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

    public Predateur getPredateur() {
        return predateur;
    }

    public void setPredateur(Predateur predateur) {
        this.predateur = predateur;
    }

    public boolean estLibre(){
        return objet == null && personnage == null && animal == null && decor == null && predateur == null;
    }

    public boolean estRefuge(){
        return decor != null && animal == null;
    }
}
