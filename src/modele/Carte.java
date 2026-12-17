package modele;

import java.util.ArrayList;
import java.util.List;

public class Carte {
    private Case[][] cases;
    private int nbLignes;
    private int nbColonnes;
    private Theme theme;
    private List<Animal> animaux;

    public Carte(int nbLignes, int nbColonnes, Theme theme) {
        this.cases = new Case[nbLignes][nbColonnes];
        this.nbLignes = nbLignes;
        this.nbColonnes = nbColonnes;
        this.theme = theme;
        this.animaux = new ArrayList<>();
        for (int i = 0; i < nbLignes; i++) {
            for (int j = 0; j < nbColonnes; j++) {
                this.cases[i][j] = new Case(i,j);
            }
        }
    }

    public int getNbLignes() {
        return nbLignes;
    }

    public int getNbColonnes() {
        return nbColonnes;
    }

    public Case getCase(int x, int y){
        if (x < 0 || x >= nbLignes || y < 0 || y >= nbColonnes) return null;
        return cases[x][y];
    }

    public Case caseVoisine(Case c, Direction d){
        return getCase(c.getPositionX() + d.getdX(), c.getPositionY() + d.getdY());
    }

    public List<Case> getVoisines(Case c){
        List<Case> cases = new ArrayList<>();
        for (Direction d: Direction.values()) {
            if (caseVoisine(c,d)!=null) cases.add(caseVoisine(c,d));
        }
        return cases;
    }

    public Case caseVideLaPlusProche(Case c){
        for (Direction d: Direction.values()) {
            Case v = caseVoisine(c,d);
            if (v!=null && v.estLibre()) return v;
        }
        return null;
    }

    public Case caseDuPersonnage() {
        for (int i = 0; i < nbLignes; i++) {
            for (int j = 0; j < nbColonnes; j++) {
                if (this.cases[i][j].getPersonnage()!=null) return this.cases[i][j];
            }
        }
        return null;
    }

    public Case caseDe(Animal a) {
        for (int i = 0; i < nbLignes; i++) {
            for (int j = 0; j < nbColonnes; j++) {
                if (this.cases[i][j].getAnimal()==a) return this.cases[i][j];
            }
        }
        return null;
    }

    public boolean ajouterAnimal(int ligne, int colonne) {
        Case c = getCase(ligne, colonne);
        if(c==null || !c.estLibre()){
            return false;
        }
        Animal a = theme.creerAnimal();
        c.setAnimal(a);
        animaux.add(a);
        return true;
    }

    public List<Animal> getAnimaux() {
        return animaux;
    }

    public void placer(int ligne, int colonne, char symbole){
        Case c = getCase(ligne, colonne);
        if (c==null) return;
        Decor decor = theme.creerDecor(symbole);
        Nourriture nourriture = theme.creerNourriture(symbole);
        if(symbole=='E' || symbole == 'S' && !c.estLibre()){
            Animal a = theme.creerAnimal();
            c.setAnimal(a);
            animaux.add(a);
            return ;
        }
        if (decor != null) c.setDecor(decor);
        else if (nourriture != null) c.setNourriture(nourriture);
    }
}
