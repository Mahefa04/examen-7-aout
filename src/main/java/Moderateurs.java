package main.java;

import java.sql.Date;

public class Moderateurs extends UtilisateurStandards{
    public Moderateurs(String identifiant, String nomUtilisateur, String email, Date date) {
        super(identifiant, nomUtilisateur, email, date);
    }

    @Override
    public void creerUnePulication() {
        super.creerUnePulication();
    }

    @Override
    public void faireUnCommentaire() {
        super.faireUnCommentaire();
    }

    public void supprimerUnePulication() {

    }

    public void supprimerUnCommentaire() {

    }
}
