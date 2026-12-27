package demo;

import java.util.List;
import javax.persistence.EntityManager;

final class Resultat {
    static void etudiant(EntityManager em, Long id, String etape) {
        List<Object[]> lignes = em.createQuery(
            "SELECT e.nom, e.prenom, e.age, e.email, e.departement.nom FROM Etudiant e WHERE e.id = :id",
            Object[].class).setParameter("id", id).getResultList();
        System.out.printf("%s | Etudiant %d | ", etape, id);
        if (lignes.isEmpty()) {
            System.out.println("aucune ligne");
            return;
        }
        Object[] e = lignes.get(0);
        System.out.printf("%s %s | %s ans | %s | %s%n", e[0], e[1], e[2], e[3], e[4]);
    }
}
