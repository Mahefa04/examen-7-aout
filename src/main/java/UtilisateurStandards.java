package main.java;

import java.sql.Date;

public class UtilisateurStandards {
    private String identifiant;
    private String nomUtilisateur;
    private String email;
    private Date date;
    private Publication publication;

    public UtilisateurStandards(String identifiant, String nomUtilisateur, String email, Date date) {
        this.identifiant = identifiant;
        this.nomUtilisateur = nomUtilisateur;
        this.email = email;
        this.date = Date.valueOf(date.toLocalDate());
    }

    public void creerUnePulication() {

    }

    public void faireUnCommentaire() {

    }
}
