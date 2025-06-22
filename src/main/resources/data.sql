-- ================================
-- Address-Datensätze
-- ================================

INSERT INTO address (id) VALUES (101); -- Anna, nur id
INSERT INTO address (id, street, city, state, zip_code, country) VALUES
    (102, 'Musterstraße 10', 'Musterstadt', 'Bayern', '12345', 'Deutschland'); -- Max, volle Adresse
INSERT INTO address (id) VALUES (103); -- Admin, nur id


-- ================================
-- Benutzer 
-- ================================

-- anna 
INSERT INTO users (
    id, firstname, lastname, age, birthday, number, email, password, notes, role,
    is_premium_user, premium_until, message_counter, address_id
) VALUES (
    101, 'Anna', 'Mustermann', 25, '01.01.1999', '+491234567890', 'anna@example.com',
    '{bcrypt}$2a$10$PFuT.IAbU7xp5.cs3kfu.Ojqlla24draRk9We0brSV2i4j3chL80C',
    'pass123.', 'USER', false, NULL, 0, 101
);

-- max 
INSERT INTO users (
    id, firstname, lastname, age, birthday, number, email, password, notes, role,
    is_premium_user, premium_until, message_counter, address_id
) VALUES (
    102, 'Max', 'Beispiel', 30, '15.03.1994', '+49111222333', 'max@example.com',
    '{bcrypt}$2a$10$9964NcNOdPr0Od7BDp87L.VRufiuz3W56civ8x9iXZHU0A3lQLtZi',
    'securepass.', 'USER', true, '2025-12-31', 5, 102
);

-- admin 
INSERT INTO users (
    id, firstname, lastname, age, birthday, number, email, password, notes, role,
    is_premium_user, premium_until, message_counter, address_id
) VALUES (
    103, 'Admin', 'User', 40, '20.05.1984', '+49999888777', 'admin@example.com',
    '{bcrypt}$2a$10$k9z.ve7GJF7.ogMgFkhwlOerBp51K2m9YeL4o/8Z4cWBKRHytVxGW',
    'admin123', 'ADMIN', false, NULL, 0, 103
);


-- ================================
-- FriendLists (1:1 zu Usern)
-- ================================
INSERT INTO friend_list (id, user_id) VALUES (201, 101); -- Anna
INSERT INTO friend_list (id, user_id) VALUES (202, 102); -- Max
INSERT INTO friend_list (id, user_id) VALUES (203, 103); -- Admin

-- ================================
-- Freundschaften (bidirektional)
-- Anna (201) ↔ Max (202)
-- Max (202) ↔ Admin (203)
-- ================================
INSERT INTO user_friends (friend_list_id, friend_id) VALUES (201, 102);
INSERT INTO user_friends (friend_list_id, friend_id) VALUES (202, 101);
INSERT INTO user_friends (friend_list_id, friend_id) VALUES (202, 103);
INSERT INTO user_friends (friend_list_id, friend_id) VALUES (203, 102);

-- ================================
-- Event-Log-Einträge
-- ================================

--INSERT INTO event_log (id, aggregate_id, event_type, payload, failed_at, error_message, resolved) VALUES
 --(1001, 101, 'USER_UPDATED', '{"id":101,"newFields":{"firstname":"Anna"}}', NULL, NULL, false),
 --(1002, 102, 'USER_UPDATED', '{"id":102,"newFields":{"firstname":"Max"}}', NULL, NULL, false),
 --(1003, 103, 'USER_UPDATED', '{"id":103,"newFields":{"firstname":"Admin"}}', NULL, NULL, false);

--INSERT INTO outbox_event (id, aggregate_id, event_type, payload, created_at, published, retry_count, last_tried_at)
--VALUES (1, 10001, 'USER_UPDATED', '{"id":101,"newFields":{"firstname":"Anna"}}', '2025-06-22T12:00:00Z', false, 0, NULL);

--INSERT INTO outbox_event (id, aggregate_id, event_type, payload, created_at, published, retry_count, last_tried_at)
--VALUES (2, 100002, 'USER_UPDATED', '{"id":102,"newFields":{"firstname":"Max"}}', '2025-06-22T12:01:00Z', false, 0, NULL);

--INSERT INTO outbox_event (id, aggregate_id, event_type, payload, created_at, published, retry_count, last_tried_at)
--VALUES (3, 100003, 'USER_UPDATED', '{"id":103,"newFields":{"firstname":"Admin"}}', '2025-06-22T12:02:00Z', false, 0, NULL);

INSERT INTO outbox_event (
    aggregate_id, event_type, payload, created_at, published, retry_count, last_tried_at
) VALUES
    (10001,  'USER_UPDATED', '{"id":101,"newFields":{"firstname":"Anna"}}',  '2025-06-22T12:00:00Z', false, 0, NULL),
    (100002, 'USER_UPDATED', '{"id":102,"newFields":{"firstname":"Max"}}',   '2025-06-22T12:01:00Z', false, 0, NULL),
    (100003, 'USER_UPDATED', '{"id":103,"newFields":{"firstname":"Admin"}}', '2025-06-22T12:02:00Z', false, 0, NULL);
