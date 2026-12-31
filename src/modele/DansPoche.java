package modele;

public class DansPoche implements EtatAnimal {
    private final int tour; //tours restants
    private final EtatAnimal etatP; //etat precedent
    public DansPoche(int tour,EtatAnimal etatP){
        this.tour=tour;
        this.etatP=etatP;
    }
    @Override
    public void jouerTour(Animal a, Carte carte, Personnage p) {
        if (tour > 1) {
            a.setEtat(new DansPoche(tour - 1,etatP));
            return;
        }                                     //le dernier tour
        Case dest = carte.caseVideLaPlusProche(carte.caseDuPersonnage());  //Le personnage le posera à côté de lui après trois tours.
        if (dest != null) { //cherche une case vide autour pour déposer l'écureuil
            p.deposerAnimal();
            dest.setAnimal(a);
            a.setEtat(etatP); //on récupère l'état précédent de l'animal et on lui redonne
        }
    }

    @Override
    public Couleur getCouleur() {
        return Couleur.VIOLET;
    }
}
