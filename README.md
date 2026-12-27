# Gestion universitaire avec JPA

Ce petit projet utilise JPA et Hibernate pour gérer des étudiants, leurs cartes et leurs inscriptions aux cours dans MySQL.

## Pour démarrer

1. Ouvre le projet Maven dans ton IDE avec Java 11 ou une version plus récente.
2. Si tu pars de zéro, exécute `sql/schema.sql` puis `sql/data.sql` dans MySQL.
3. Vérifie le port, le nom d’utilisateur et le mot de passe dans `src/main/resources/META-INF/persistence.xml`. Le port configuré est `3307`.

## Les démos

Chaque classe du dossier `src/main/java/demo` dont le nom commence par `Demo` a son propre `main`.

Commence par `DemoCRUD`. Tu verras dans la console que l’âge passe à 22 ans dans le code mais reste à 21 ans en base jusqu’au `merge`.

- `DemoLecture` lit un étudiant par son identifiant.
- `DemoJPQL` filtre et trie les étudiants et affiche leur département.
- `DemoTransaction` montre comment l’âge revient de 30 à 20 ans après un `rollback`.
- `DemoAssociations` ajoute un étudiant, lui attribue une carte et l’inscrit à deux cours, puis annule le tout.
