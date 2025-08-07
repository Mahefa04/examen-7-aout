package main.java;

import java.util.List;
import java.util.stream.Collectors;

public class Groupe {
    private String name;
    private List<UtilisateurStandards> utilisateurStandards;
    private List<Moderateurs> moderateurs;
    private List<Publication> publications;
    private List<Administrateurs> administrateurs;

    public Groupe(String name, List<UtilisateurStandards> utilisateurStandards, List<Moderateurs> moderateurs, List<Publication> publications, List<Administrateurs> administrateurs) {
        this.name = name;
        this.utilisateurStandards = utilisateurStandards;
        this.moderateurs = moderateurs;
        this.publications = publications;
        this.administrateurs = administrateurs;
    }

    public void chercherUnePublication(String motCle) {

    }

    public void vérifierUnUtilisateur() {

    }

    public void compterNombreTotalDePulication() {
        return List<Publication> publication.length();
    }
}
