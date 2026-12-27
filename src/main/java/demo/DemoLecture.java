package demo;

import entity.Etudiant;
import util.JpaUtil;
import javax.persistence.EntityManager;

public class DemoLecture {
    public static void main(String[] args) {
        EntityManager entityManager = JpaUtil.getEntityManager();
        try {
            Etudiant etudiant = entityManager.find(Etudiant.class, 1L);
            System.out.println("Etudiant : " + etudiant);
            entityManager.clear();
            Etudiant reference = entityManager.getReference(Etudiant.class, 1L);
            System.out.println("Identifiant : " + reference.getId());
            System.out.println("Nom : " + reference.getNom());
        } finally {
            entityManager.close();
            JpaUtil.shutdown();
        }
    }
}
