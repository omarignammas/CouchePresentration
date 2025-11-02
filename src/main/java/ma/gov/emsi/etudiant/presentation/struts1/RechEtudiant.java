/*package ma.gov.emsi.etudiant.presentation.struts1;

import ma.gov.emsi.etudiant.metier.IEtudiantMetier;
import ma.gov.emsi.etudiant.model.Etudiant;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.DynaActionForm;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.rmi.Naming;


public class RechEtudiant extends Action {

    private IEtudiantMetier metier;


    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
                                 HttpServletRequest request, HttpServletResponse response)
            throws Exception {


        if (metier == null) {
            metier = (IEtudiantMetier) Naming.lookup("rmi://127.0.0.1:2023/etudiantService");
            System.out.println("✓ RechEtudiant: Connexion RMI établie");
        }


        EtudiantForm etudiantForm = (EtudiantForm) form;
        String cin = etudiantForm.getCin();



        if (cin == null || cin.trim().isEmpty()) {
            request.setAttribute("error", "Veuillez saisir un CIN");
            return mapping.findForward("error");
        }

        Etudiant etudiant = metier.searchEtudiantByCin(cin.trim());

        if (etudiant != null) {
            request.setAttribute("etudiant", etudiant);
            request.setAttribute("success", "Étudiant trouvé avec succès");
            System.out.println("✓ Étudiant trouvé: " + cin);
            return mapping.findForward("success");
        } else {
            request.setAttribute("error", "Aucun étudiant trouvé avec le CIN: " + cin);
            return mapping.findForward("error");
        }
    }
}*/