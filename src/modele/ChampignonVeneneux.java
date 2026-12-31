package modele;

public class ChampignonVeneneux extends Nourriture{

    public ChampignonVeneneux() {
        super('M');
    }

    @Override
    public EtatAnimal getEtatApresRepas(){
        return new Junkie(5);
    }
}
