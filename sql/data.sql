USE gestion_universitaire_jpa;

INSERT INTO departement (nom) VALUES ('informatique'), ('maths'), ('physique');

INSERT INTO etudiant (nom,prenom,age,email,departement_id) VALUES
('amrani','sara',20,'sara@example.com', 1),
('benali','adam',22,'adam@example.com', 1),
('zaki','lina',19,'lina@example.com', 2),
('idrissi','ali',21,'ali@example.com', 3),
('mansouri','nora',23,'nora@example.com', 2);

INSERT INTO cours (titre, coefficient) VALUES
('java', 3), ('SQL', 2),('algebre', 4),('optique', 2);

INSERT INTO carte_etudiant (numero,date_expiration,etudiant_id) VALUES
('C001', '2028-06-30', 1),('C002','2028-06-30',2),('C003','2028-06-30',3);

INSERT INTO etudiant_cours VALUES (1,1),(1,2),(2,1),(3,3),(4,4);
