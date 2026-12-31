package modele;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public abstract class Predateur {
    protected static final Random hasard = new Random();
    private final char symbole;

    protected Predateur(char symbole) {
        this.symbole = symbole;
    }
}