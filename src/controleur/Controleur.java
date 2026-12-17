package controleur;

import java.util.ArrayList;
import java.util.List;

import modele.*;
import vue.Ihm;

public class Controleur {

    private static final int CHARGER = 2;
    private static final int QUITTER = 7;
    private final Jeu jeu;
    private final Ihm ihm;

    public Controleur(Jeu jeu, Ihm ihm) {
        this.jeu = jeu;
        this.ihm = ihm;
    }

    public void lancer() {
        demarrer();

        int choix;

        do {
            ihm.afficherCarte(jeu.getCarte());
            choix = ihm.afficherMenuActions();
            traiterAction(choix);

        } while (choix != QUITTER);
    }

    private void demarrer() {
        int choix = ihm.afficherMenuDemarrage();
        boolean charge = false;
        if (choix == CHARGER) {
            while (!charge) {
                try {
                    jeu.chargerCarte(ihm.demanderNomFichier());
                    charge = true;

                } catch (Exception e) {
                    ihm.afficherMessage(
                            "Fichier introuvable ou invalide."
                    );
                }
            }
            return;
        }

        Theme theme = ihm.demanderTheme().equalsIgnoreCase("jungle")
                ? Jungle.getInstance()
                :Foret.getInstance();
        jeu.creerCarte(theme);
    }

    private void traiterAction(int choix) {
        boolean reussi = true;
        switch (choix) {
            case 1:
                reussi = jeu.deplacer(ihm.demanderDirection());
                break;
            case 2 :{
                List<Case> voisins = jeu.getObjetsVoisins();
                if (voisins.isEmpty()) {
                    reussi = false;
                } else {
                    List<String> libelles = new ArrayList<>();
                    for (Case c : voisins) {
                        libelles.add(String.valueOf(c.getNourriture().getSymbole()));
                    }
                    int index = ihm.demanderChoix(libelles);
                    reussi = jeu.ramasser(voisins.get(index));
                }
                break;
            }
            case 3: {
                List<Nourriture> inventaire = jeu.getPersonnage().getInventaire().getContenu();
                if (inventaire.isEmpty()) {
                    reussi = false;
                } else {
                    List<String> libelles = new ArrayList<>();
                    for (Nourriture n : inventaire) {
                        libelles.add(String.valueOf(n.getSymbole()));
                    }
                    int index = ihm.demanderChoix(libelles);
                    reussi = jeu.poser(index);
                }
                break;
            }
            case 4: {
                List<Animal> animaux = jeu.getAnimauxVoisins();
                if (animaux.isEmpty()) {
                    reussi = false;
                } else {
                    List<String> libelles = new ArrayList<>();
                    for (Animal a : animaux) {
                        libelles.add(String.valueOf(a.getSymbole()));
                    }
                    int index = ihm.demanderChoix(libelles);
                    reussi = jeu.seBattre(animaux.get(index));
                }
                break;
            }
            case 5:
                reussi = false; // Protéger un animal : itération 2
                break;
            case 6: {
                List<Nourriture> inventaire = jeu.getPersonnage().getInventaire().getContenu();
                if (inventaire.isEmpty()) {
                    reussi = false;
                } else {
                    List<String> libelles = new ArrayList<>();
                    for (Nourriture n : inventaire) {
                        libelles.add(String.valueOf(n.getSymbole()));
                    }
                    int index = ihm.demanderChoix(libelles);
                    Direction d = ihm.demanderDirection();
                    reussi = jeu.lancerNourriture(index, d);
                }
                break;
            }
            case QUITTER:
                ihm.afficherMessage("Au revoir !");
                break;
            default:
                ihm.afficherMessage("Choix invalide.");
                break;
        }
        if (!reussi) {
            ihm.afficherMessage("Action impossible.");
        }
    }
}
