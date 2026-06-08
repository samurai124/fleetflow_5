-- Insert Admin
INSERT INTO user (nom, email, password, role) VALUES ('Admin User', 'admin@fleetflow.com', '$2a$10$8.UnVuG9HHgffUDAlk8qfOuVGkqRzgVymGe07xd00DMxs.TVuHOn2', 'ROLE_ADMIN');
INSERT INTO admin (id) VALUES (LAST_INSERT_ID());

-- Insert Manager
INSERT INTO user (nom, email, password, role) VALUES ('Manager User', 'manager@fleetflow.com', '$2a$10$8.UnVuG9HHgffUDAlk8qfOuVGkqRzgVymGe07xd00DMxs.TVuHOn2', 'ROLE_MANAGER');
INSERT INTO manager (id) VALUES (LAST_INSERT_ID());

-- Insert Chauffeurs
INSERT INTO user (nom, email, password, role) VALUES ('Jean Chauffeur', 'jean@fleetflow.com', '$2a$10$8.UnVuG9HHgffUDAlk8qfOuVGkqRzgVymGe07xd00DMxs.TVuHOn2', 'ROLE_CHAUFFEUR');
INSERT INTO chauffeur (id, permis_type, disponible) VALUES (LAST_INSERT_ID(), 'C', TRUE);

INSERT INTO user (nom, email, password, role) VALUES ('Pierre Chauffeur', 'pierre@fleetflow.com', '$2a$10$8.UnVuG9HHgffUDAlk8qfOuVGkqRzgVymGe07xd00DMxs.TVuHOn2', 'ROLE_CHAUFFEUR');
INSERT INTO chauffeur (id, permis_type, disponible) VALUES (LAST_INSERT_ID(), 'B', TRUE);

-- Insert Clients
INSERT INTO user (nom, email, password, role) VALUES ('Client A', 'clientA@gmail.com', '$2a$10$8.UnVuG9HHgffUDAlk8qfOuVGkqRzgVymGe07xd00DMxs.TVuHOn2', 'ROLE_CLIENT');
INSERT INTO client (id) VALUES (LAST_INSERT_ID());

INSERT INTO user (nom, email, password, role) VALUES ('Client B', 'clientB@gmail.com', '$2a$10$8.UnVuG9HHgffUDAlk8qfOuVGkqRzgVymGe07xd00DMxs.TVuHOn2', 'ROLE_CLIENT');
INSERT INTO client (id) VALUES (LAST_INSERT_ID());

-- Insert Vehicles
INSERT INTO vehicule (matricule, type, capacite, statut) VALUES ('ABC-123', 'CAMION', 10.5, 'Disponible');
INSERT INTO vehicule (matricule, type, capacite, statut) VALUES ('DEF-456', 'VAN', 3.0, 'Disponible');
INSERT INTO vehicule (matricule, type, capacite, statut) VALUES ('GHI-789', 'CAMIONETTE', 1.5, 'Maintenance');

-- Insert Deliveries
INSERT INTO livraison (date_livraison, adresse_depart, adresse_destination, statut, client_id, vehicule_id, chauffeur_id) 
SELECT '2026-06-08', 'Paris', 'Lyon', 'ENCOURS', 
    (SELECT id FROM user WHERE email = 'clientA@gmail.com'), 
    (SELECT id FROM vehicule WHERE matricule = 'ABC-123'), 
    (SELECT id FROM user WHERE email = 'jean@fleetflow.com');

INSERT INTO livraison (date_livraison, adresse_depart, adresse_destination, statut, client_id, vehicule_id, chauffeur_id) 
SELECT '2026-06-09', 'Marseille', 'Nice', 'ENATTENTE', 
    (SELECT id FROM user WHERE email = 'clientB@gmail.com'), 
    (SELECT id FROM vehicule WHERE matricule = 'DEF-456'), 
    (SELECT id FROM user WHERE email = 'pierre@fleetflow.com');
