package modele;

public class Singe extends Animal {
    private int compteurNourriture;

    public Singe(){
        super('S',new StrategieSinge());
        this.compteurNourriture = 0;
    }

    @Override
    public int getDureeSatiete() {
        return 3;
    }

    @Override
    public void gererAmitie(boolean procheDuPersonnage){
        if (procheDuPersonnage) {
            compteurNourriture++;
            if (compteurNourriture >= 2) {
                devenirAmi();
            }
        } else {
            compteurNourriture = 0;
        }
    }

    @Override
    public void recevoirCoup() {
        super.recevoirCoup();
        compteurNourriture = 0;
    }
}
