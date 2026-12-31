package modele;

public class Refugie implements EtatAnimal{
    private final boolean percher;
    private final EtatAnimal etatP; //pour qu'on sache il était comment avant de se percher

    public Refugie(boolean percher,EtatAnimal etatP){
        this.percher=percher;
        this.etatP=etatP;
    }
    @Override
    public void jouerTour(Animal a, Carte carte, Personnage p){

    }


}
