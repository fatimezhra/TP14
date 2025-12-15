package ma.projet.bean;

public class Profile implements Identifiable {
    // 1. Ajout d'un compteur statique pour gérer les ID automatiquement
    private static int count = 0;

    private int id;
    private String code;
    private String libelle;

    // 2. Nouveau constructeur avec 2 arguments seulement
    // L'ID est généré automatiquement ici
    public Profile(String code, String libelle) {
        this.id = ++count; // On incrémente le compteur pour avoir un ID unique (1, 2, 3...)
        this.code = code;
        this.libelle = libelle;
    }

    // Vous pouvez garder l'ancien constructeur si vous voulez aussi pouvoir forcer un ID
    public Profile(int id, String code, String libelle) {
        this.id = id;
        this.code = code;
        this.libelle = libelle;
    }

    @Override
    public int getId() {
        return id;
    }

    public String getCode() { return code; }
    public String getLibelle() { return libelle; }

    public void setCode(String code) { this.code = code; }
    public void setLibelle(String libelle) { this.libelle = libelle; }

    @Override
    public String toString() {
        return "Profile{" + "id=" + id + ", code='" + code + "', libelle='" + libelle + "'}";
    }
    public void setDescription(String description) {
        this.libelle = description;
    }
}