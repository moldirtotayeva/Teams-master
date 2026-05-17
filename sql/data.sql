INSERT INTO users (login, password) VALUES
                                        ('admin', 'admin123'),
                                        ('user1', 'user1'),
                                        ('user2', 'user2'),
                                        ('user3', 'user3'),
                                        ('user4', 'user4'),
                                        ('user5', 'user5');

INSERT INTO roles (name) VALUES
                             ('ADMIN'),
                             ('USER');

INSERT INTO user_roles (user_id, role_id) VALUES
                                              (1, 1), -- admin -> ADMIN
                                              (2, 2),
                                              (3, 2),
                                              (4, 2),
                                              (5, 2),
                                              (6, 2);

INSERT INTO players (user_id, name, age, gender, height, weight, info, accepted) VALUES
                                                                                     (3, 'John Doe', 20, 'MALE', 180.5, 75.0, 'Forward player', true),
                                                                                     (4, 'Mike Smith', 22, 'MALE', 178.0, 72.5, 'Defender', true),
                                                                                     (5, 'Alex Johnson', 19, 'MALE', 182.3, 78.2, 'Midfielder', true),
                                                                                     (6, 'Chris Lee', 21, 'MALE', 175.0, 70.0, 'Goalkeeper', false);

INSERT INTO teams (name, score, place) VALUES
                                           ('Tigers', 10, 1),
                                           ('Lions', 8, 2),
                                           ('Eagles', 6, 3);

INSERT INTO team_players (team_id, player_id) VALUES
                                                  (1, 1),
                                                  (1, 2),
                                                  (2, 3),
                                                  (3, 4);

INSERT INTO schedule (first_team, second_team, match_date) VALUES
                                                               (1, 2, '2026-04-10 15:00:00'),
                                                               (1, 3, '2026-04-12 18:00:00'),
                                                               (2, 3, '2026-04-15 20:00:00');

UPDATE roles SET name = 'ROLE_ADMIN' WHERE name = 'ADMIN';
UPDATE roles SET name = 'ROLE_USER' WHERE name = 'USER';

UPDATE users
SET password = '$2a$10$sKLyTkyHJJNrMGdHXWmoiOcRvlzUgkh7jSQ1weSACKq1FqcwZtQ3G'
WHERE login = 'admin';

UPDATE users
SET password = '$2a$10$sKLyTkyHJJNrMGdHXWmoiOcRvlzUgkh7jSQ1weSACKq1FqcwZtQ3G'
WHERE login = 'user1';

UPDATE users
SET password = '$2a$10$sKLyTkyHJJNrMGdHXWmoiOcRvlzUgkh7jSQ1weSACKq1FqcwZtQ3G'
WHERE login = 'user2';

UPDATE users
SET password = '$2a$10$sKLyTkyHJJNrMGdHXWmoiOcRvlzUgkh7jSQ1weSACKq1FqcwZtQ3G'
WHERE login = 'user3';

UPDATE users
SET password = '$2a$10$sKLyTkyHJJNrMGdHXWmoiOcRvlzUgkh7jSQ1weSACKq1FqcwZtQ3G'
WHERE login = 'user4';

UPDATE users
SET password = '$2a$10$sKLyTkyHJJNrMGdHXWmoiOcRvlzUgkh7jSQ1weSACKq1FqcwZtQ3G'
WHERE login = 'user5';

UPDATE teams SET score = 0 WHERE score IS NULL;