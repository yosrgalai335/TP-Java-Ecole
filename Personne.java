package ecole;

public abstract class Personne {

    // Attributs
    private String nom;
    private String prenom;
    private String email;

    // Constructeur
    public Personne(String nom, String prenom, String email) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
    }

    // Getters
    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getEmail() {
        return email;
    }

    // Méthode abstraite
    public abstract String getRole();

    // Afficher les informations
    public void afficherInfos() {
        System.out.println("Role : " + getRole());
        System.out.println("Nom : " + nom);
        System.out.println("Prenom : " + prenom);
        System.out.println("Email : " + email);
    }
}

