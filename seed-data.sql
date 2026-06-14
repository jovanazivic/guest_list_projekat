-- Dodatni primer podataka za The Guest List (srpska imena, razni RSVP statusi)
-- Pokrenuti nad bazom guest_list, ne diraj postojece redove

INSERT INTO guest (created_at, first_name, last_name, note, phone, rsvp_status, table_id) VALUES
(NOW(), 'Marko', 'Jovanovic', NULL, '+381 64 123 4567', 'CONFIRMED', 1),
(NOW(), 'Jelena', 'Nikolic', NULL, '+381 63 234 5678', 'PENDING', 1),
(NOW(), 'Stefan', 'Djordjevic', 'Putuje van zemlje', '+381 65 345 6789', 'DECLINED', NULL),
(NOW(), 'Milica', 'Stojanovic', NULL, '+381 60 456 7890', 'CONFIRMED', 2),
(NOW(), 'Nikola', 'Pavlovic', NULL, '+381 64 567 8901', 'CONFIRMED', 3),
(NOW(), 'Ivana', 'Ilic', NULL, '+381 63 678 9012', 'PENDING', 4),
(NOW(), 'Aleksandar', 'Markovic', 'Vegetarijanac', '+381 65 789 0123', 'CONFIRMED', 4),
(NOW(), 'Teodora', 'Popovic', NULL, '+381 60 890 1234', 'DECLINED', NULL),
(NOW(), 'Filip', 'Tomic', NULL, '+381 64 901 2345', 'CONFIRMED', 1),
(NOW(), 'Jovana', 'Lazic', 'Alergija na orasaste plodove', '+381 63 012 3456', 'PENDING', 2),
(NOW(), 'Dusan', 'Mitrovic', NULL, '+381 65 123 4567', 'CONFIRMED', 3),
(NOW(), 'Katarina', 'Simic', NULL, '+381 60 234 5678', 'CONFIRMED', 4),
(NOW(), 'Vladimir', 'Kostic', NULL, '+381 64 345 6789', 'PENDING', NULL),
(NOW(), 'Sara', 'Radovic', 'Boravi u inostranstvu', '+381 63 456 7890', 'DECLINED', NULL);
