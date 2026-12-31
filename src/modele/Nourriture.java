package modele;

public abstract class Nourriture extends Objet {
    protected Nourriture(char s){
        super(s);
    }

    public EtatAnimal getEtatApresRepas() {
        return null; // null veut dire pas d'effet special animal devient rassasié
    }
}
