package ecole;

public class Main {
    public static void main(String[] args) {
        // Creation de deux etudiants
        Etudiant e1 = new Etudiant(
            "Galai", "Yosr", "yosr@gmail.com", 1001);
        Etudiant e2 = new Etudiant(
            "Ben Ali", "Amira", "amira@gmail.com", 1002);
        // Ajouter les notes
        e1.ajouterNote(15);
        e1.ajouterNote(17);
        e1.ajouterNote(14);

        e2.ajouterNote(12);
        e2.ajouterNote(16);
        e2.ajouterNote(13);
        // Creation de deux enseignants
        Enseignant ens1 = new Enseignant(
            "Trabelsi", "Ahmed", "ahmed@gmail.com",
            "Informatique", 20);
        Enseignant ens2 = new Enseignant(
            "Mansour", "Sonia", "sonia@gmail.com",
            "Mathematiques", 18);
        // Tableau polymorphique
        Personne[] personnes = {
            e1, e2, ens1, ens2};
        // Affichage des informations
        for (Personne p : personnes) {
            System.out.println("----------------------");
            p.afficherInfos();}
        // Creation d'un cours
        Cours cours = new Cours("Programmation Java", ens1);
        // Inscription des etudiants
        cours.ajouterEtudiant(e1);
        cours.ajouterEtudiant(e2);
        // Afficher le meilleur etudiant
        System.out.println("\n===== BONUS : MEILLEUR ETUDIANT =====");
        System.out.println("Cours : " + cours.getIntitule());
        cours.afficherMeilleurEtudiant();}}
