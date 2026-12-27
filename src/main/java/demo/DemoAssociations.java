package demo;

import entity.*;
import java.time.LocalDate;
import util.JpaUtil;
import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

public class DemoAssociations {
    public static void main(String[] args) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Departement dep = em.find(Departement.class, 1L);
            System.out.println("Effectif initial : " + dep.getEtudiants().size());
            Etudiant e = new Etudiant("test", "sam", 20, "asso@example.org", dep);
            dep.getEtudiants().add(e);
            em.persist(e);
            Long etudiantId = e.getId();
            Resultat.etudiant(em, etudiantId, "Insertion provisoire");
            System.out.println("Effectif provisoire : " + effectif(em));
            CarteEtudiant carte = new CarteEtudiant("TP-" + etudiantId, LocalDate.now().plusYears(1), e);
            e.setCarte(carte);
            em.persist(carte);
            em.flush();
            em.clear();
            e = em.find(Etudiant.class, etudiantId);
            System.out.println("Carte provisoire : " + e.getCarte());
            for (long id = 1; id <= 2; id++) {
                Cours cours = em.find(Cours.class, id);
                e.getCours().add(cours);
                cours.getEtudiants().add(e);
                em.flush();
                em.clear();
                e = em.find(Etudiant.class, etudiantId);
                System.out.println("Cours provisoires : " + e.getCours());
            }
            tx.rollback();
            em.clear();
            Resultat.etudiant(em, etudiantId, "Apres annulation");
            System.out.println("Effectif final : " + effectif(em));
            System.out.println("Cartes restantes : " + em.createQuery(
                "SELECT COUNT(c) FROM CarteEtudiant c WHERE c.etudiant.id = :id", Long.class)
                .setParameter("id", etudiantId).getSingleResult());
            System.out.println("Inscriptions restantes : " + em.createNativeQuery(
                "SELECT COUNT(*) FROM etudiant_cours WHERE etudiant_id = ?")
                .setParameter(1, etudiantId).getSingleResult());
        } catch (RuntimeException erreur) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw erreur;
        } finally {
            em.close();
            JpaUtil.shutdown();
        }
    }

    private static long effectif(EntityManager em) {
        return em.createQuery("SELECT COUNT(e) FROM Etudiant e WHERE e.departement.id = 1", Long.class)
            .getSingleResult();
    }
}
