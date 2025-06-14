-- Benutzer: Anna (USER)
INSERT INTO users (
    firstname, lastname, age, birthday, number, email, password, notes, role,
    is_premium_user, premium_until, message_counter 
) VALUES (
    'Anna', 'Mustermann', 25, '1999-01-01', '+491234567890', 'anna@example.com',
    '{bcrypt}$2a$10$PFuT.IAbU7xp5.cs3kfu.Ojqlla24draRk9We0brSV2i4j3chL80C',
    'Mag Katzen.', 'USER', false, NULL, 0
);

-- Benutzer: Max (USER, Premium)
INSERT INTO users (
    firstname, lastname, age, birthday, number, email, password, notes, role,
    is_premium_user, premium_until, message_counter
) VALUES (
    'Max', 'Beispiel', 30, '1994-03-15', '+49111222333', 'max@example.com',
    '{bcrypt}$2a$10$9964NcNOdPr0Od7BDp87L.VRufiuz3W56civ8x9iXZHU0A3lQLtZi',
    'Mag Hunde.', 'USER', true, '2025-12-31', 5
);

-- Benutzer: Admin (ADMIN)
INSERT INTO users (
    firstname, lastname, age, birthday, number, email, password, notes, role,
    is_premium_user, premium_until, message_counter
) VALUES (
    'Admin', 'User', 40, '1984-05-20', '+49999888777', 'admin@example.com',
    '{bcrypt}$2a$10$k9z.ve7GJF7.ogMgFkhwlOerBp51K2m9YeL4o/8Z4cWBKRHytVxGW',
    'Hat alle Rechte.', 'ADMIN', false, NULL, 0
);

-- Freundeslisten
INSERT INTO friend_list (user_id) VALUES
(1),
(2),
(3);
