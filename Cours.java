package ecole;

import java.util.ArrayList;

public class Cours {

    // Attributs
    private String intitule;
    private Enseignant enseignantResponsable;
    private ArrayList<Etudiant> listeEtudiants;
    // Constructeur
    public Cours(String intitule, Enseignant enseignantResponsable) {
        this.intitule = intitule;
        this.enseignantResponsable = enseignantResponsable;
        this.listeEtudiants = new ArrayList<>();}
    // Ajouter un etudiant
    public void ajouterEtudiant(Etudiant etudiant) {
        listeEtudiants.add(etudiant);
        System.out.println("Etudiant ajoute au cours !"); }
    // Afficher le meilleur etudiant
    public void afficherMeilleurEtudiant() {
        if (listeEtudiants.isEmpty()) {
            System.out.println("Aucun etudiant inscrit.");
            return;}
        Etudiant meilleur = listeEtudiants.get(0);
        for (Etudiant e : listeEtudiants) {
            if (e.calculerMoyenne() > meilleur.calculerMoyenne()) {
                meilleur = e;}}
        System.out.println("Meilleur etudiant du cours :");
        meilleur.afficherInfos();}
    // Getters
    public String getIntitule() {
        return intitule;}
    public Enseignant getEnseignantResponsable() {
        return enseignantResponsable;}}

