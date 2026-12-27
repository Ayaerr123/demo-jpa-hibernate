package demo;

import entity.Departement;
import entity.Etudiant;
import util.JpaUtil;
import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;

public class DemoCRUD {
    public static void main(String[] args) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Departement dep = em.find(Departement.class, 1L);
            Etudiant e = new Etudiant("test", "camille", 20, "crud@example.org", dep);
            em.persist(e);
            tx.commit();
            Long id = e.getId();
            Resultat.etudiant(em, id, "Insertion");

            em.clear();
            tx.begin();
            e = em.find(Etudiant.class, id);
            System.out.println("Lecture | " + e);
            e.setAge(21);
            tx.commit();
            Resultat.etudiant(em, id, "Modification");

            em.detach(e);
            e.setAge(22);
            Resultat.etudiant(em, id, "Age local " + e.getAge() + " ans, en base");
            tx.begin();
            em.merge(e);
            tx.commit();
            Resultat.etudiant(em, id, "Fusion");

            em.clear();
            tx.begin();
            em.remove(em.find(Etudiant.class, id));
            tx.commit();
            Resultat.etudiant(em, id, "Suppression");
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
