CREATE TABLE Team (
    team_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    logo VARCHAR(255),
    captain_id BIGINT,         
    captain_name VARCHAR(100),
    players JSON,               
    matches_played INT DEFAULT 0,
    wins INT DEFAULT 0,
    losses INT DEFAULT 0,
    organizer_id BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (organizer_id) REFERENCES Organizer(organizer_id)
);

CREATE TABLE Organizer (
    organizer_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE,
    phone VARCHAR(20),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE TeamRegistration (
    reg_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    team_id BIGINT NOT NULL,
    tournament_id BIGINT NOT NULL,
    reg_date DATE NOT NULL,
    FOREIGN KEY (team_id) REFERENCES Team(team_id)
   
);

INSERT INTO organizers (created_at, email, name, phone)
VALUES
(NOW(6), 'ravi.kumar@example.com', 'Ravi Kumar', '9876543210'),
(NOW(6), 'priya.sharma@example.com', 'Priya Sharma', '9123456780'),
(NOW(6), 'arjun.reddy@example.com', 'Arjun Reddy', '9988776655'),
(NOW(6), 'meera.nair@example.com', 'Meera Nair', '9012345678'),
(NOW(6), 'vijay.verma@example.com', 'Vijay Verma', '9098765432');

