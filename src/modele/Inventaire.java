package modele;

import java.util.ArrayList;
import java.util.List;

public class Inventaire {
    private List<Objet> objets;

    public Inventaire() {
        objets = new ArrayList<>();
    }

    public void ajouter(Objet o) {
        objets.add(o);
    }

    public Objet retirer(int index) {
        return objets.remove(index);
    }

    public boolean estVide() {
        return objets.isEmpty();
    }

    public List<Objet> getContenu() {
        return objets;
    }
}
