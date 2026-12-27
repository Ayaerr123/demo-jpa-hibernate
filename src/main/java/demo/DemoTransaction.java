package demo;

import entity.Departement;
import entity.Etudiant;
import util.JpaUtil;
import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

public class DemoTransaction {
    public static void main(String[] args) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            Departement dep = em.find(Departement.class, 1L);
            Etudiant e = new Etudiant("test", "alae", 20, "transaction@example.org", dep);
            em.persist(e);
            tx.commit();
            Long id = e.getId();
            Resultat.etudiant(em, id, "Insertion validee");
            tx.begin();
            e.setAge(30);
            em.flush();
            Resultat.etudiant(em, id, "Modification provisoire");
            tx.rollback();
            em.clear();
            tx.begin();
            Etudiant relu = em.find(Etudiant.class, id);
            Resultat.etudiant(em, id, "Apres annulation");
            int ageRelu = relu.getAge();
            em.remove(relu);
            tx.commit();
            Resultat.etudiant(em, id, "Suppression");
            if (ageRelu != 20) {
                throw new IllegalStateException("L'age attendu apres rollback est 20 ans");
            }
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
}
