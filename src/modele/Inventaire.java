package modele;

import java.util.ArrayList;
import java.util.List;

public class Inventaire {
    private List<Nourriture> nourritures;

    public Inventaire() {
        nourritures = new ArrayList<>();
    }

    public void ajouter(Nourriture n) {
        nourritures.add(n);
    }

    public Nourriture retirer(int index) {
        return nourritures.remove(index);
    }

    public boolean estVide() {
        return nourritures.isEmpty();
    }

    public List<Nourriture> getContenu() {
        return nourritures;
    }
}
