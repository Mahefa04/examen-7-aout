package main.java;

import java.sql.Date;

public class Administrateurs extends Moderateurs{
    public Administrateurs(String identifiant, String nomUtilisateur, String email, Date date) {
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

    @Override
    public void supprimerUnePulication() {
        super.supprimerUnePulication();
    }

    @Override
    public void supprimerUnCommentaire() {
        super.supprimerUnCommentaire();
    }

    public void supprimerUnUtilisateur() {

    }
}
