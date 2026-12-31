package modele;

public class ChampignonVeneneux extends Champignon{

    public ChampignonVeneneux() {
        super('V');
    }

    @Override
    public EtatAnimal getEtatApresRepas(){
        return new Junkie(5);
    }
}
