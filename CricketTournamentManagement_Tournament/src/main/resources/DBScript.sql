CREATE DATABASE tournament_db;

USE tournament_db;

CREATE TABLE tournament (
  id bigint NOT NULL AUTO_INCREMENT,
  created_at datetime(6) DEFAULT NULL,
  end_date date DEFAULT NULL,
  location varchar(255) DEFAULT NULL,
  name varchar(255) NOT NULL,
  start_date date DEFAULT NULL,
  updated_at datetime(6) DEFAULT NULL,
  PRIMARY KEY (`id`)
);

CREATE TABLE tournament_teams (
  team_id bigint NOT NULL,
  tournament_id bigint NOT NULL,
  PRIMARY KEY (team_id,tournament_id),
  CONSTRAINT FOREIGN KEY (tournament_id) REFERENCES tournament (id)
);

INSERT INTO tournament (name, location, start_date, end_date)
VALUES
('Champions Cup', 'Mumbai', '2025-09-15', '2025-09-25'),
('National Cricket League', 'Delhi', '2025-10-01', '2025-10-10'),
('Premier Trophy', 'Bangalore', '2025-11-05', '2025-11-15'),
('Global Cricket Series', 'Chennai', '2025-12-01', '2025-12-12');

