USE universite_jpa;
CREATE TABLE tp_etudiantconcrete AS SELECT p.id,p.nom,e.cne FROM personne p JOIN etudiant e ON p.id=e.id;
ALTER TABLE tp_etudiantconcrete ADD PRIMARY KEY(id);
CREATE TABLE tp_enseignantconcrete AS SELECT p.id,p.nom,e.specialite FROM personne p JOIN enseignant e ON p.id=e.id;
ALTER TABLE tp_enseignantconcrete ADD PRIMARY KEY(id);
CREATE TABLE tp_etudiantbase AS SELECT p.id,p.nom,e.cne FROM personne p JOIN etudiant e ON p.id=e.id;
ALTER TABLE tp_etudiantbase ADD PRIMARY KEY(id);
CREATE TABLE tp_enseignantbase AS SELECT p.id,p.nom,e.specialite FROM personne p JOIN enseignant e ON p.id=e.id;
ALTER TABLE tp_enseignantbase ADD PRIMARY KEY(id);
CREATE TABLE tp_unique AS
 SELECT p.id,p.nom,e.cne,a.specialite,
 IF(e.id IS NULL,'Enseignant','Etudiant') AS type_personne
 FROM personne p LEFT JOIN etudiant e ON e.id=p.id LEFT JOIN enseignant a ON a.id=p.id;
ALTER TABLE tp_unique ADD PRIMARY KEY(id);