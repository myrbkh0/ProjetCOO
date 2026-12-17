package modele;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Jeu {
    private static final int TAILLE = 10;
    private Carte carte;
    private Personnage personnage;
    private int numeroTour;

    public void creerCarte(Theme theme) {
        Carte carte = new Carte(TAILLE, TAILLE, theme);
        Personnage personnage = new Personnage();
        numeroTour = 0;
        carte.caseVideLaPlusProche(carte.getCase(0, 0)).setPersonnage(personnage);
    }

    public void chargerCarte(String fichier) {
        List<String> lignes = new ArrayList<>();
        try {
            lignes = Files.readAllLines(Path.of(fichier));

        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        int numLine = 0;
        Theme theme = lignes.remove(numLine)=="F"? Foret.getInstance():Jungle.getInstance();
        int nbl= Integer.parseInt(lignes.remove(numLine));
        int nbcollonne = Integer.parseInt(lignes.remove(numLine));
        Carte nouvelle = new Carte(nbl, nbcollonne,theme );
        Personnage joueur = new Personnage();
        boolean joueurPlace = false;
        for (int y = 0; y < nbl; y++) {
            for (int x = 0; x < nbcollonne; x++) {
                char s = lignes.get(y).charAt(x);
                nouvelle.placer(y,x,s);
            }
        }
        if (!joueurPlace) {
            throw new IllegalArgumentException("Aucun personnage disponible");
        }
        carte = nouvelle;
        personnage = joueur;
        numeroTour = 0;
    }

    public boolean deplacer(Direction d) {
        Case depart = carte.caseDuPersonnage();
        Case arrivee = carte.caseVoisine(depart, d);
        if (arrivee == null || !arrivee.estLibre()) {
            return false;
        }
        depart.setPersonnage(null);
        arrivee.setPersonnage(personnage);
        faireJouerAnimaux();
        return true;
    }

    public boolean ramasser() {
        Case ici = carte.caseDuPersonnage();
        List<Case> proches = new ArrayList<>();
        proches.add(ici);
        proches.addAll(carte.getVoisines(ici));
        for (Case c : proches) {
            if (c.getNourriture() != null) {
                personnage.getInventaire().ajouter(c.getNourriture());
                c.setNourriture(null);
                faireJouerAnimaux();
                return true;
            }
        }
        return false;
    }

    public boolean poser(int index, Direction d) {
        Case cible = carte.caseVoisine(carte.caseDuPersonnage(), d);
        if (cible == null || !cible.estLibre() || cible.getNourriture() != null ||
                personnage.getInventaire().estVide()) {
            return false;
        }
        cible.setNourriture(personnage.getInventaire().retirer(index));
        faireJouerAnimaux();
        return true;
    }

    public boolean lancerNourriture(int index, Direction d) {
        if (personnage.getInventaire().estVide()) {
            return false;
        }
        Case derniere = null;
        Case suivante = carte.caseVoisine(carte.caseDuPersonnage(), d);
        while (suivante != null && suivante.estLibre() && suivante.getNourriture() == null) {
            derniere = suivante;
            suivante = carte.caseVoisine(suivante, d);
        }
        Animal touche = suivante == null ? null : suivante.getAnimal();
        if (touche == null && derniere == null) {
            return false;
        }
        Nourriture n = personnage.getInventaire().retirer(index);
        if (touche != null) {
            touche.manger(n, true);
        } else {
            derniere.setNourriture(n);
        }
        faireJouerAnimaux();
        return true;
    }

    public boolean seLiberer() {
        if (personnage.getAnimalPorte() == null) {
            return false;
        }
        Case libre = carte.caseVideLaPlusProche(carte.caseDuPersonnage());
        if (libre == null) {
            return false;
        }
        libre.setAnimal(personnage.deposerAnimal());
        faireJouerAnimaux();
        return true;
    }

    public boolean interagirAnimal(boolean porter) {
        for (Case c : carte.getVoisines(carte.caseDuPersonnage())) {
            Animal a = c.getAnimal();
            if (a == null) {
                continue;
            }
            if (!porter) {
                a.recevoirCoup();
            } else if (a.estAmi() && personnage.getAnimalPorte() == null) {
                personnage.porter(a);
                c.setAnimal(null);
            } else {
                continue;
            }
            faireJouerAnimaux();
            return true;
        }
        return false;
    }

    private void faireJouerAnimaux() {
        numeroTour++;
        for (Animal a : new ArrayList<>(carte.getAnimaux())) {
            a.jouerTour(carte, personnage);

        }
    }

    public Carte getCarte() {
        return carte;
    }

    public Personnage getPersonnage() {
        return personnage;
    }

}