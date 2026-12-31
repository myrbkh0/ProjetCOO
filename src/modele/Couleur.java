package modele;

public enum Couleur {
    NOIR("\u001B[30m"),
    ROUGE("\u001B[31m"),
    VERT("\u001B[32m"),
    JAUNE("\u001B[33m"),
    BLEU("\u001B[34m"),
    VIOLET("\u001B[35m"),
    RESET("\u001B[0m");

    private final String code;

    Couleur(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}