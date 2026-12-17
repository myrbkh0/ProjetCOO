package vue;

import modele.Carte;
import modele.Direction;
import java.util.List;
import java.util.Scanner;
import modele.Animal;
import modele.Case;
import modele.Couleur;


public class Ihm {
    private final Scanner scanner = new Scanner(System.in); //pour la lecture de ce que le joueur tape

    private int lireEntier(int minim,int maxi){
        int n;
        do{  //gérer les erreurs de saisie (faire en sorte qu'on est bien dans l'intervalle autorisé)
            System.out.println("Choix ("+minim+" à "+maxi+") :");
            while (!scanner.hasNextInt()) { //gérer quand le joueur entre autre chose qu'un nombre
                System.out.println("Erreur, veuillez entrer un nombre.");
                scanner.next();
            }
            n = scanner.nextInt();
            scanner.nextLine();
            if (n < minim || n > maxi) { // nombre hors de l'intervalle autorisé
                System.out.println("Choix invalide.");
            }
        } while (n < minim || n > maxi);
        return n;
    }

    public void afficherMessage(String msg){
        System.out.println(msg);
    }

    public int afficherMenuDemarrage(){
        System.out.println("Jeu");
        System.out.println("1. Création d'une nouvelle carte");
        System.out.println("2. Charger une carte depuis un fichier");
        return lireEntier(1, 2);
    }

    public String demanderTheme(){
        System.out.println("Choisis un thème :");
        System.out.println("1. Forêt");
        System.out.println("2. Jungle");
        return (lireEntier(1, 2) == 1) ? "Forêt" : "Jungle"; //demande au joueur de taper 1 ou 2 si ==1 alors c'est Forêt sinon c'est jungle
    }

    public String demanderNomFichier(){
        while (true) { //on peut faire un do while c'est la même chose
            System.out.println("Entre le nom du fichier de carte :");
            String nom = scanner.nextLine().trim();
            if (!nom.isEmpty()) return nom;
            System.out.println("Le nom ne peut pas être vide.");
        }
    }

    public void afficherCarte(Carte carte) {
        for (int y = 0; y < carte.getNbLignes(); y++) {        // chaque ligne
            StringBuilder ligne = new StringBuilder();
            for (int x = 0; x < carte.getNbColonnes(); x++) {  // chaque colonne
                ligne.append(symboleDe(carte.getCase(x, y)));
            }
            System.out.println(ligne);
        }
    }

    private String symboleDe(Case c) { // choisit ce qu'on affiche dans la case, par ordre de priorité
        if (c.getPersonnage() != null) return "@";
        if (c.getAnimal() != null) {
            Animal a = c.getAnimal();
            return a.getCouleur().getCode() + a.getSymbole() + Couleur.RESET.getCode();
        }
        if (c.getNourriture() != null) return String.valueOf(c.getNourriture().getSymbole());
        if (c.getDecor() != null) return String.valueOf(c.getDecor().getSymbole());
        return " ";
    }

    public int afficherMenuActions(){
        System.out.println("1- Se déplacer");
        System.out.println("2- Ramasser un objet");
        System.out.println("3- Poser un objet");
        System.out.println("4- Se battre");
        System.out.println("5- Protéger un animal");
        System.out.println("6- Lancer la nourriture");
        System.out.println("7- Quitter le jeu");
        return lireEntier(1, 7);
    }

    public Direction demanderDirection(){
        Direction[] directions = Direction.values(); //renvoie tabl avec ttes les direction N,NE etC...
        System.out.println("Choisis la direction :");
        int numero = 1;
        for (Direction d : directions) { //pour chaque direction on affiche son nom et un numéro
            System.out.println(numero + "- " + d);
            numero++;
        }
        return directions[lireEntier(1, directions.length) - 1]; //-1 car le tab commence à 0
    }

    public int demanderChoix(List<String> options){ //faire choisir au joueur un élément qui change selon la situation
        int c = 1; //un compteur qui commence à 1
        for (String option : options) {
            System.out.println(c + "- " + option);
            c++;
        }
        return lireEntier(1, options.size()) - 1; //on demande au joueur un nombre entre un intervalle précis et ensuite on convertit son choix en prenant en compte que le choix de position Java commence à 0
    }

    public boolean demanderConfirmation(){
        while (true) { //on ne sait pas combien de fois le joueur vas se tromper
            System.out.println("Tu confirmes ? (o/n)");
            String r = scanner.nextLine().trim().toLowerCase(); //lire la réponse du joueur
            if (r.equals("o") || r.equals("oui")) return true;
            if (r.equals("n") || r.equals("non")) return false;
            System.out.println("Réponds par o ou n."); //si le joueur à tapé autre chose (message erreur)
        }
    }

}
