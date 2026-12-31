package modele;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Jeu {
    private static final int NB_LIGNES = 35;
    private static final int NB_COLONNES = 100;
    private final Random r = new Random();
    private Carte carte;
    private Personnage personnage;
    private int numeroTour = 0;

    public void creerCarte(Theme theme) {
        this.carte = new Carte(NB_LIGNES, NB_COLONNES, theme);
        personnage = new Personnage();
        numeroTour = 0;
        for (int i = 0; i < NB_LIGNES; i++){
            for (int j = 0; j < NB_COLONNES; j++){
                double pourcentage = r.nextDouble() * 100;
                if (pourcentage < 12) {
                    char[] symbolesDecor = carte.getTheme().getSymbolesDecor();
                    carte.placer(i, j, symbolesDecor[r.nextInt(symbolesDecor.length)]);
                } else if (pourcentage < 15) {
                    char[] symbolesNourriture = carte.getTheme().getSymbolesNourriture();
                    carte.placer(i, j, symbolesNourriture[r.nextInt(symbolesNourriture.length)]);
                } else if (pourcentage < 15.3) {
                    char[] symbolesAnimal = carte.getTheme().getSymbolesAnimal();
                    carte.placer(i, j, symbolesAnimal[r.nextInt(symbolesAnimal.length)]);
                } else if (pourcentage < 15.5) {
                    char[] symbolesPierres = {'2', '3'};
                    carte.placer(i, j, symbolesPierres[r.nextInt(symbolesPierres.length)]);
                }
            }
        }
        Case c;
        do {
            c = carte.getCase(r.nextInt(NB_LIGNES), r.nextInt(NB_COLONNES));
        }
        while (!c.estLibre());
        c.setPersonnage(personnage);
    }

    public void chargerCarte(String fichier) {
        List<String> lignes;
        try {
            lignes = Files.readAllLines(Path.of(fichier));

        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        String lettre = lignes.remove(0);
        Theme theme = switch (lettre) {
            case "F" -> Foret.getInstance();
            case "J" -> Jungle.getInstance();
            default -> throw new IllegalArgumentException("Fichier Invalide");
        };
        int nbLignes = Integer.parseInt(lignes.remove(0));
        int nbColonnes = Integer.parseInt(lignes.remove(0));
        Carte carte = new Carte(nbLignes, nbColonnes, theme);
        Personnage joueur = new Personnage();
        boolean joueurPlace = false;
        for (int y = 0; y < lignes.size() && y < nbLignes; y++) {
            for (int x = 0; x < nbColonnes; x++) {
                if (x < lignes.get(y).length()) {
                    char s = lignes.get(y).charAt(x);
                    if (s=='@') {
                        carte.getCase(y,x).setPersonnage(joueur);
                        joueurPlace = true;
                    } else {
                        carte.placer(y,x,s);
                    }
                }
            }
        }
        if (!joueurPlace) {
            throw new IllegalArgumentException("Aucun personnage disponible");
        }
        this.carte = carte;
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

    public boolean ramasser(Case c) {
        if (c==null || c.getObjet() == null) return false;
        personnage.getInventaire().ajouter(c.getObjet());
        c.setObjet(null);
        faireJouerAnimaux();
        return true;
    }

    public boolean poser(int index) {
        Case cible = carte.caseVideLaPlusProche(carte.caseDuPersonnage());
        if (cible == null || personnage.getInventaire().estVide()) {
            return false;
        }
        cible.setObjet(personnage.getInventaire().retirer(index));
        faireJouerAnimaux();
        return true;
    }

    public boolean lancerNourriture(int index, Direction d) {
        Case cible = carte.caseVoisine(carte.caseDuPersonnage(), d);
        if (cible == null || personnage.getInventaire().estVide() || !cible.estLibre()) {
            return false;
        }
        if (!(personnage.getInventaire().getContenu().get(index) instanceof Nourriture)) return false;
        cible.setObjet(personnage.getInventaire().retirer(index));
        faireJouerAnimaux();
        return true;
    }

    public boolean seBattre(Animal a){
        if (a==null) return false;
        a.recevoirCoup();
        faireJouerAnimaux();
        return true;
    }

    public List<Animal> getAnimauxVoisins() {
        List<Animal> voisins = new ArrayList<>();
        for (Case c : carte.getVoisines(carte.caseDuPersonnage())){
            if (c.getAnimal()!=null) voisins.add(c.getAnimal());
        }
        return voisins;
    }

    public List<Case> getObjetsVoisins(){
        List<Case> voisins = new ArrayList<>();
        for (Case c : carte.getVoisines(carte.caseDuPersonnage())){
            if (c.getObjet()!=null) voisins.add(c);
        }
        return voisins;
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