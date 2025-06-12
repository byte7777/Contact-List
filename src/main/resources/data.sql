-- Adresse für User 1
INSERT INTO address (id, street, city, zip_code, country)
VALUES (1, 'Musterstraße 1', 'Musterstadt', '12345', 'Deutschland');

-- Adresse für User 2
INSERT INTO address (id, street, city, zip_code, country)
VALUES (2, 'Beispielweg 2', 'Beispielstadt', '54321', 'Deutschland');

-- User 1
INSERT INTO users (
    id, firstname, lastname, age, birthday, number, email, password, notes, role, is_premium_user, premium_until, message_counter, address_id
) VALUES (
    1, 'Max', 'Mustermann', 25, '2000-01-01', '0123456789', 'max@muster.de', 'password1', 'Notizen zu Max', 'USER', false, NULL, 0, 1
);

-- User 2
INSERT INTO users (
    id, firstname, lastname, age, birthday, number, email, password, notes, role, is_premium_user, premium_until, message_counter, address_id
) VALUES (
    2, 'Erika', 'Musterfrau', 28, '1997-02-02', '0987654321', 'erika@muster.de', 'password2', 'Notizen zu Erika', 'USER', true, '2025-12-31', 5, 2
);

-- FriendList für User 1
INSERT INTO friend_list (id, user_id)
VALUES (1, 1);

-- FriendList für User 2
INSERT INTO friend_list (id, user_id)
VALUES (2, 2);

-- Beispielhafte FriendRequests: Max sendet an Erika
INSERT INTO friend_request (id, sender_id, receiver_id, status)
VALUES (1, 1, 2, 'PENDING');
