package ecole;

public class Etudiant extends Personne {
    // Attributs spécifiques
    private int matricule;
    private double[] notes;
    private int nbNotes;
    // Constructeur
    public Etudiant(String nom, String prenom, String email,
                    int matricule) {
        super(nom, prenom, email);
        this.matricule = matricule;
        this.notes = new double[10];
        this.nbNotes = 0; }
    // Ajouter une note
    public void ajouterNote(double note) {
        if (nbNotes < notes.length) {
            notes[nbNotes] = note;
            nbNotes++;
            System.out.println("Note ajoutee avec succes !");
        } else {
            System.out.println("Le tableau des notes est plein !");}}
    // Calculer la moyenne
    public double calculerMoyenne() {

        if (nbNotes == 0) {
            return 0;}
        double somme = 0;
        for (int i = 0; i < nbNotes; i++) {
            somme += notes[i];}
        return somme / nbNotes;}
   // Retourner le role
    @Override
    public String getRole() {
        return "Etudiant";}
    // Afficher les informations
    @Override
    public void afficherInfos() {
        super.afficherInfos();
        System.out.println("Matricule : " + matricule);
        System.out.println("Moyenne : " + calculerMoyenne());   }}

