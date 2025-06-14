-- Adressen
INSERT INTO address (id, street, city, zip_code, country) VALUES
(1, 'Musterstraße 1', 'Musterstadt', '12345', 'Deutschland'),
(2, 'Beispielweg 5', 'Beispielhausen', '67890', 'Deutschland'),
(3, 'Adminstraße 99', 'Adminstadt', '99999', 'Deutschland');

-- Benutzer: Anna (USER)
INSERT INTO users (
    id, firstname, lastname, age, birthday, number, email, password, notes, role,
    is_premium_user, premium_until, message_counter, address_id
) VALUES (
    1, 'Anna', 'Mustermann', 25, '01.01.1999', '+491234567890', 'anna@example.com',
    '$2a$10$InUjjGbgjGH4GB8r1GnvkOrMFXT5DW9rkzvTbsF9RnGYO1qfqoyFO', -- pass123
    'Mag Katzen.', 'USER', false, NULL, 0, 1
);

-- Benutzer: Max (USER, Premium)
INSERT INTO users (
    id, firstname, lastname, age, birthday, number, email, password, notes, role,
    is_premium_user, premium_until, message_counter, address_id
) VALUES (
    2, 'Max', 'Beispiel', 30, '15.03.1994', '+49111222333', 'max@example.com',
    '$2a$10$mZfP3OcPDJpTeLMGkDHysO.8rk0CD4BozoyPH7RClAoPl6a6UrT/q', -- securepass
    'Mag Hunde.', 'USER', true, '2025-12-31', 5, 2
);

-- Benutzer: Admin (ADMIN)
INSERT INTO users (
    id, firstname, lastname, age, birthday, number, email, password, notes, role,
    is_premium_user, premium_until, message_counter, address_id
) VALUES (
    3, 'Admin', 'User', 40, '20.05.1984', '+49999888777', 'admin@example.com',
    '$2a$10$wSg/ccB9x2plIWVAd0WBkODq8fDB2a2TxmhN2Wc8ewvAm0mc/9zDO', -- admin123
    'Hat alle Rechte.', 'ADMIN', false, NULL, 0, 3
);

-- Freundeslisten
INSERT INTO friend_list (id, user_id) VALUES
(1, 1),
(2, 2),
(3, 3);
