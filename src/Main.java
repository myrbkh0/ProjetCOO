import controleur.Controleur;
import modele.Jeu;
import vue.Ihm;


public class Main {

    public static void main(String[] args){
        Jeu jeu = new Jeu();
        Ihm ihm =new Ihm();
        Controleur controleur = new Controleur(jeu,ihm);
        controleur.lancer();

    }
}
