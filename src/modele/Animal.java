package modele;

public abstract class Animal{
    private char symbole;
    private EtatAnimal etat;
    private StrategieAlimentation strategie;
    private boolean ami;
    protected int toursRassasie;

    public Animal(char s, StrategieAlimentation strategie) {
        this.symbole = s;
        this.strategie = strategie;
        this.etat = Affame.getInstance();    // on part du principe qu'il a faim par défaut
        this.ami = false;
        this.toursRassasie = 0;
    }

    public void jouerTour(Carte carte,Personnage p){
        etat.jouerTour(this, carte, p); //animal décide pas lui même c'est son état qui décide
    }

    public void setEtat(EtatAnimal e){
        this.etat=e;
    }

    public void manger(Nourriture n, boolean procheDuPersonnage){
        EtatAnimal effet = n.getEtatApresRepas();  //c'est la nourriture qui dicte l'état
        if (effet != null) {
            setEtat(effet);
        } else {
            setEtat(Rassasie.getInstance());
        }
        toursRassasie = 0;
        gererAmitie(procheDuPersonnage);
    }

    protected void gererAmitie(boolean procheDuPersonnage) {
        if (procheDuPersonnage) devenirAmi();
    }

    public void recevoirCoup(){
        this.ami = false;
    }

    protected void devenirAmi(){
        this.ami = true;
    }

    public boolean estAmi(){
        return ami;
    }

    public char getSymbole(){
        return symbole;
    }

    public StrategieAlimentation getStrategie() {
        return strategie;
    }

    public Couleur getCouleur() {
        if (ami) return Couleur.VIOLET;
        return etat.getCouleur();
    }

    public void passerUnTourRassasie() {
        toursRassasie++;
        if (toursRassasie >= getDureeSatiete()) { // assez de tours passés
            setEtat(Affame.getInstance());        // il a de nouveau faim
        }
    }

    public abstract int getDureeSatiete();
}
