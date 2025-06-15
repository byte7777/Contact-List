-- ================================
-- Benutzer: Anna (USER)
-- ================================
INSERT INTO users (
    id, firstname, lastname, age, birthday, number, email, password, notes, role,
    is_premium_user, premium_until, message_counter
) VALUES (
    1, 'Anna', 'Mustermann', 25, '1999-01-01', '+491234567890', 'anna@example.com',
    '{bcrypt}$2a$10$PFuT.IAbU7xp5.cs3kfu.Ojqlla24draRk9We0brSV2i4j3chL80C',
    'pass123.', 'USER', false, NULL, 0
);

-- ================================
-- Benutzer: Max (USER, Premium)
-- ================================
INSERT INTO users (
    id, firstname, lastname, age, birthday, number, email, password, notes, role,
    is_premium_user, premium_until, message_counter
) VALUES (
    2, 'Max', 'Beispiel', 30, '1994-03-15', '+49111222333', 'max@example.com',
    '{bcrypt}$2a$10$9964NcNOdPr0Od7BDp87L.VRufiuz3W56civ8x9iXZHU0A3lQLtZi',
    'securepass.', 'USER', true, '2025-12-31', 5
);

-- ================================
-- Benutzer: Admin (ADMIN)
-- ================================
INSERT INTO users (
    id, firstname, lastname, age, birthday, number, email, password, notes, role,
    is_premium_user, premium_until, message_counter
) VALUES (
    3, 'Admin', 'User', 40, '1984-05-20', '+49999888777', 'admin@example.com',
    '{bcrypt}$2a$10$k9z.ve7GJF7.ogMgFkhwlOerBp51K2m9YeL4o/8Z4cWBKRHytVxGW',
    'admin123', 'ADMIN', false, NULL, 0
);

-- ================================
-- FriendLists (1:1 zu Usern)
-- ================================
INSERT INTO friend_list (id, user_id) VALUES (1, 1); -- Anna
INSERT INTO friend_list (id, user_id) VALUES (2, 2); -- Max
INSERT INTO friend_list (id, user_id) VALUES (3, 3); -- Admin

-- ================================
-- Freundschaften (bidirektional)
-- Anna (1) ↔ Max (2)
-- Max (2) ↔ Admin (3)
-- ================================
-- Verwende den tatsächlichen Namen der Join-Tabelle:
INSERT INTO user_friends (friend_list_id, friend_id) VALUES (1, 2);
INSERT INTO user_friends (friend_list_id, friend_id) VALUES (2, 1);
INSERT INTO user_friends (friend_list_id, friend_id) VALUES (2, 3);
INSERT INTO user_friends (friend_list_id, friend_id) VALUES (3, 2);

