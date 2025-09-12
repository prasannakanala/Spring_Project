CREATE DATABASE tournament_db;

USE tournament_db;

CREATE TABLE tournament (
   id bigint NOT NULL AUTO_INCREMENT,
   created_at datetime(6) DEFAULT NULL,
   end_date date DEFAULT NULL,
   location varchar(255) DEFAULT NULL,
   name varchar(255) NOT NULL,
   organizer_user_name varchar(255) DEFAULT NULL,
   start_date date DEFAULT NULL,
   status enum('CANCELLED','IN_PROGRESS','SCHEDULED') DEFAULT 'SCHEDULED',
   updated_at datetime(6) DEFAULT NULL,
   PRIMARY KEY (`id`)
); 


CREATE TABLE tournament_teams (
  team_id bigint NOT NULL,
  tournament_id bigint NOT NULL,
  PRIMARY KEY (team_id,tournament_id),
  CONSTRAINT FOREIGN KEY (tournament_id) REFERENCES tournament (id)
);

INSERT INTO tournament (created_at, end_date, location, name, organizer_user_name, start_date, status, updated_at)
VALUES
('2025-09-01 10:00:00', '2025-09-10', 'Mumbai', 'Mumbai Premier League', 'organiser1', '2025-09-01', 'SCHEDULED', '2025-09-01 10:00:00'),
('2025-09-02 11:00:00', '2025-09-12', 'Delhi', 'Delhi Smash Cup', 'organiser2', '2025-09-02', 'IN_PROGRESS', '2025-09-02 11:00:00'),
('2025-09-03 12:00:00', '2025-09-14', 'Kolkata', 'Kolkata Cricket Challenge', 'organiser3', '2025-09-03', 'CANCELLED', '2025-09-03 12:00:00'),
('2025-09-04 13:00:00', '2025-09-15', 'Chennai', 'Chennai Super Sixes', 'organiser4', '2025-09-04', 'SCHEDULED', '2025-09-04 13:00:00'),
('2025-09-05 14:00:00', '2025-09-16', 'Bangalore', 'Bangalore Strikers Cup', 'organiser5', '2025-09-05', 'IN_PROGRESS', '2025-09-05 14:00:00'),
('2025-03-01 09:00:00', '2025-05-30', 'India', 'Indian Premier League (IPL)', 'organiser1', '2025-03-01', 'SCHEDULED', '2025-03-01 09:00:00'),
('2025-12-01 10:00:00', '2026-01-28', 'Australia', 'Big Bash League (BBL)', 'organiser2', '2025-12-01', 'SCHEDULED', '2025-12-01 10:00:00');


INSERT INTO tournament_teams (team_id, tournament_id) VALUES
(1, 1),
(2, 1),

(1, 2),
(2, 2),
(3, 2),

(3, 3),

(1, 4),
(3, 4),

(1, 5),
(2, 5),
(3, 5),

(2, 6),
(3, 6),

(1, 7),
(2, 7);
