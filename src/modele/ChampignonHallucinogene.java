package modele;

public class ChampignonHallucinogene extends Nourriture{
    public ChampignonHallucinogene() {
        super('h');
    }

    @Override
    public EtatAnimal getEtatApresRepas(){
        return new SansPeur(3);
    }
}
