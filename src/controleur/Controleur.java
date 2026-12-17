package controleur;

import java.util.ArrayList;
import java.util.List;

import modele.Direction;
import modele.Foret;
import modele.Jeu;
import modele.Jungle;
import modele.Nourriture;
import modele.Theme;
import vue.Ihm;

public class Controleur {

    private static final int CHARGER = 2;
    private static final int QUITTER = 0;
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

        Theme theme = ihm.demanderTheme().equalsIgnoreCase("jungle")
                ? Jungle.getInstance()
                 :Foret.getInstance();

        if (choix == CHARGER) {
            try {
                jeu.chargerCarte(ihm.demanderNomFichier());
                return;

            } catch (Exception e) {
                ihm.afficherMessage(
                        "Chargement impossible, nouvelle carte créée."
                );
            }
        }

        jeu.creerCarte(theme);
    }

    private void traiterAction(int choix) {

        boolean reussi = true;

        switch (choix) {

            case 1:
                reussi = jeu.deplacer(ihm.demanderDirection());
                break;

            case 2:
                reussi = jeu.ramasser();
                break;

            case 3:
            case 4: {

                List<String> options = new ArrayList<>();

                for (Nourriture n : jeu.getPersonnage()
                        .getInventaire().getContenu()) {

                    options.add(String.valueOf(n.getSymbole()));
                }

                if (options.isEmpty()) {
                    ihm.afficherMessage("Inventaire vide.");
                    return;
                }

                int index = ihm.demanderChoix(options);

                Direction d = ihm.demanderDirection();

                if (choix == 3) {
                    reussi = jeu.poser(index, d);
                } else {
                    reussi = jeu.lancerNourriture(index, d);
                }

                break;
            }

            case 5:
                reussi = jeu.seLiberer();
                break;

            case 6:
                reussi = jeu.interagirAnimal(
                        ihm.demanderConfirmation()
                );
                break;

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
