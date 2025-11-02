/*package ma.gov.emsi.etudiant.presentation.struts1;

import ma.gov.emsi.etudiant.metier.IEtudiantMetier;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.DynaActionForm;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.rmi.Naming;


public class SupEtudiant extends Action {

    private IEtudiantMetier metier;


    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
                                 HttpServletRequest request, HttpServletResponse response)
            throws Exception {

        if (metier == null) {
            metier = (IEtudiantMetier) Naming.lookup("rmi://127.0.0.1:2023/etudiantService");
            System.out.println("✓ SupEtudiant: Connexion RMI établie");
        }

        EtudiantForm etudiantForm = (EtudiantForm) form;
        String cin = etudiantForm.getCin();

        if (cin == null || cin.trim().isEmpty()) {
            request.setAttribute("error", "Veuillez saisir un CIN à supprimer");
            return mapping.findForward("error");
        }

        boolean result = metier.deleteEtudiant(cin.trim());

        if (result) {
            request.setAttribute("success", "Étudiant supprimé avec succès (CIN: " + cin + ")");
            System.out.println("✓ Étudiant supprimé: " + cin);
            return mapping.findForward("success");
        } else {
            request.setAttribute("error", "Aucun étudiant trouvé avec le CIN: " + cin);
            return mapping.findForward("error");
        }
    }
}*/