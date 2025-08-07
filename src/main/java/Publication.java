package main.java;

import java.sql.Date;

public class Publication {
    private int id;
    private String aueur;
    private String contenu;
    private Date dateDePublication;

    public Publication(int id, String aueur, String contenu, Date dateDePublication) {
        this.id = id;
        this.aueur = aueur;
        this.contenu = contenu;
        this.dateDePublication = dateDePublication;
    }

    public void getId() {

    }

    public boolean cotains(String motCle) {
        if ((contenu.toLowerCase()).contains(motCle.toLowerCase())) {
            return true;
        }
        return false;
    }
}
