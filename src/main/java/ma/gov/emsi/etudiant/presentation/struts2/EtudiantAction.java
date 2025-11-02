package ma.gov.emsi.etudiant.presentation.struts2;

import com.opensymphony.xwork2.ActionSupport;
import ma.gov.emsi.etudiant.metier.IEtudiantMetier;
import ma.gov.emsi.etudiant.model.Etudiant;
import java.rmi.Naming;

public class EtudiantAction extends ActionSupport {

    private String cin;
    private String nom;
    private String prenom;
    private String email;

    private Etudiant etudiant;

    private IEtudiantMetier metier;

    public String getCin() { return cin; }
    public void setCin(String cin) { this.cin = cin; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Etudiant getEtudiant() { return etudiant; }
    public void setEtudiant(Etudiant etudiant) { this.etudiant = etudiant; }


    private void connecterRMI() throws Exception {
        if (metier == null) {
            metier = (IEtudiantMetier) Naming.lookup(
                    "rmi://127.0.0.1:2023/etudiantService"
            );
        }
    }

    public String ajouter() {
        try {
            connecterRMI();

            if (cin == null || cin.trim().isEmpty() ||
                    nom == null || nom.trim().isEmpty() ||
                    prenom == null || prenom.trim().isEmpty() ||
                    email == null || email.trim().isEmpty()) {

                addActionError("Tous les champs sont obligatoires");
                return INPUT; // Retourne au formulaire
            }

            Etudiant nouvelEtudiant = new Etudiant(
                    cin.trim(), nom.trim(), prenom.trim(), email.trim()
            );

            boolean result = metier.addEtudiant(nouvelEtudiant);

            if (result) {
                this.etudiant = nouvelEtudiant;
                addActionMessage("Étudiant ajouté avec succès");
                return SUCCESS;
            } else {
                addActionError("Échec de l'ajout de l'étudiant");
                return ERROR;
            }

        } catch (Exception e) {
            addActionError("Erreur : " + e.getMessage());
            return ERROR;
        }
    }


    public String rechercher() {
        try {
            connecterRMI();

            if (cin == null || cin.trim().isEmpty()) {
                addActionError("Veuillez saisir un CIN");
                return INPUT;
            }

            etudiant = metier.searchEtudiantByCin(cin.trim());

            if (etudiant != null) {
                addActionMessage("Étudiant trouvé avec succès");
                return SUCCESS;
            } else {
                addActionError("Aucun étudiant trouvé avec le CIN: " + cin);
                return ERROR;
            }

        } catch (Exception e) {
            addActionError("Erreur : " + e.getMessage());
            return ERROR;
        }
    }


    public String supprimer() {
        try {
            connecterRMI();

            if (cin == null || cin.trim().isEmpty()) {
                addActionError("Veuillez saisir un CIN à supprimer");
                return INPUT;
            }

            boolean result = metier.deleteEtudiant(cin.trim());

            if (result) {
                addActionMessage("Étudiant supprimé avec succès (CIN: " + cin + ")");
                return SUCCESS;
            } else {
                addActionError("Aucun étudiant trouvé avec le CIN: " + cin);
                return ERROR;
            }

        } catch (Exception e) {
            addActionError("Erreur : " + e.getMessage());
            return ERROR;
        }
    }
}