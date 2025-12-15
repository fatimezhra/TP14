package ma.projet.bean;

public class Utilisateur implements Identifiable {
    // 1. Compteur pour l'ID automatique
    private static int count = 0;

    private int id;
    private String nom;
    private String prenom;
    private String login;
    private String password;
    private Profile profile;

    // 2. Le constructeur qui manquait (Celui que votre TestApp réclame)
    // Signature : (String, String, Profile)
    public Utilisateur(String nom, String prenom, Profile profile) {
        this.id = ++count; // ID auto
        this.nom = nom;
        this.prenom = prenom;
        this.profile = profile;
        // On met des valeurs par défaut pour éviter les erreurs null
        this.login = ""; 
        this.password = "";
    }

    // 3. Un autre constructeur utile (Complet sans ID)
    public Utilisateur(String nom, String prenom, String login, String password, Profile profile) {
        this.id = ++count;
        this.nom = nom;
        this.prenom = prenom;
        this.login = login;
        this.password = password;
        this.profile = profile;
    }

    @Override
    public int getId() { return id; }

    // Getters
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getLogin() { return login; }
    public String getPassword() { return password; }
    public Profile getProfile() { return profile; }

    // Setters
    public void setNom(String nom) { this.nom = nom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public void setLogin(String login) { this.login = login; }
    public void setPassword(String password) { this.password = password; }
    public void setProfile(Profile profile) { this.profile = profile; }

    @Override
    public String toString() {
        return "Utilisateur [id=" + id + ", nom=" + nom + ", prenom=" + prenom + ", profile=" + profile.getCode() + "]";
    }
}