package modele;

public class Ecureuil extends Animal {
    public Ecureuil() {
        super('E', new StrategieEcureuil());
    }

    @Override
    public int getDureeSatiete() {
        return 5;
    }
}
