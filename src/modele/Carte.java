package modele;

import java.util.ArrayList;
import java.util.List;

public class Carte {
    private final Case[][] cases;
    private final int nbLignes;
    private final int nbColonnes;
    private final Theme theme;
    private final List<Animal> animaux;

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

    public List<Case> getVoisinesLibres(Case ici){
        List<Case> libres = new ArrayList<>();
        for (Case c : this.getVoisines(ici)) {
            if (c.estLibre()) {
                libres.add(c);
            }
        }
        return libres;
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

    public Case caseDu(Predateur predateur){
        for (int i = 0; i < nbLignes; i++) {
            for (int j = 0; j < nbColonnes; j++) {
                if (this.cases[i][j].getPredateur() == predateur) return this.cases[i][j];
            }
        }return null;
    }

    //on veut les case jusqu'à 3 de distance (dans le sujet on nous dit si à moins de 4 cases...)
    public List<Case> getCasesAutour(Case la, int r) {
        List<Case> autour = new ArrayList<>();
        autour.add(la);
        for (int i = 0; i < r; i++) {
            int t = autour.size(); //garer la taille car la liste grandit pendant le parcourt
            for (int j = 0; j < t; j++) {
                for (Case v : getVoisines(autour.get(j))) {
                    if (!autour.contains(v)) { //pour éviter d'avoir deux fois la même case
                        autour.add(v);
                    }
                }
            }
        }
        return autour;
    }

    public List<Predateur> getDangersP(Case la, int r) {
        List<Predateur> danger = new ArrayList<>();
        for (Case c : getCasesAutour(la, r)) {
            if (c.getPredateur() != null) danger.add(c.getPredateur()); //si ça vaut null alors pas de prédateurs si ça vaut pas null alors prédateur
        }                                         //on demande à c quel prédateur c'est et on l'ajoute à la fin de la liste danger
        return danger;
    }

    public List<Animal> getAnimaux() {
        return animaux;
    }

    public Theme getTheme(){
        return theme;
    }

    public void placer(int ligne, int colonne, char symbole){
        Case c = getCase(ligne, colonne);
        if (c==null) return;
        Objet pierrePrecieuse = null;
        if (symbole == '2') {
            pierrePrecieuse = new PierrePrecieuse(2);
        } else if (symbole == '3') {
            pierrePrecieuse = new PierrePrecieuse(3);
        }
        Decor decor = theme.creerDecor(symbole);
        Objet nourriture = theme.creerNourriture(symbole);
        Animal animal = theme.creerAnimal(symbole);
        if (decor != null) c.setDecor(decor);
        else if (pierrePrecieuse != null) c.setObjet(pierrePrecieuse);
        else if (nourriture != null) c.setObjet(nourriture);
        else if (animal != null && c.estLibre()) {
            c.setAnimal(animal);
            animaux.add(animal);
        }
    }
}
