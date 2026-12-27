package demo;

import entity.Etudiant;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import util.JpaUtil;
import javax.persistence.EntityManager;

public class DemoJPQL {
    public static void main(String[] args) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            System.out.println("tous les etudiants");
            TypedQuery<Etudiant> tous = em.createQuery("SELECT e FROM Etudiant e", Etudiant.class);
            for (Etudiant e : tous.getResultList()) {
                System.out.println(e);
            }
            System.out.println("noms");
            TypedQuery<String> noms = em.createQuery("SELECT e.nom FROM Etudiant e", String.class);
            for (String nom : noms.getResultList()) {
                System.out.println(nom);
            }
            System.out.println("Etudiants de plus de 20 ans");
            TypedQuery<Etudiant> filtre = em.createQuery("SELECT e FROM Etudiant e WHERE e.age > :age", Etudiant.class);
            filtre.setParameter("age", 20);
            for (Etudiant e : filtre.getResultList()) {
                System.out.println(e);
            }
            System.out.println("Etudiants par nom");
            TypedQuery<Etudiant> tri = em.createQuery("SELECT e FROM Etudiant e ORDER BY e.nom", Etudiant.class);
            for (Etudiant e : tri.getResultList()) {
                System.out.println(e);
            }
            System.out.println("noms et departements");
            Query jointure = em.createQuery("SELECT e.nom, d.nom FROM Etudiant e JOIN e.departement d");
            for (Object resultat : jointure.getResultList()) {
                Object[] ligne = (Object[]) resultat;
                System.out.println(ligne[0] + " - " + ligne[1]);
            }
            Long total = em.createQuery("SELECT COUNT(e) FROM Etudiant e", Long.class).getSingleResult();
            System.out.println("effectif : " + total);
            Etudiant unique = em.createQuery("SELECT e FROM Etudiant e WHERE e.id = :id", Etudiant.class).setParameter("id", 1L).getSingleResult();
            System.out.println("Etudiant : " + unique);
        } finally {
            em.close();
            JpaUtil.shutdown();
        }
    }
}
