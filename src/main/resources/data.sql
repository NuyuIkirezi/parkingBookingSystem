TRUNCATE TABLE bookings, vehicles, user_roles, user_profiles, users, roles, villages, sectors, districts, provinces RESTART IDENTITY CASCADE;

INSERT INTO provinces (id, name, code) VALUES
  (1, 'Kigali City', 'KG'),
  (2, 'Eastern Province', 'EP');

INSERT INTO districts (id, name, province_id) VALUES
  (1, 'Gasabo', 1),
  (2, 'Kicukiro', 1),
  (3, 'Rwamagana', 2);

INSERT INTO sectors (id, name, district_id) VALUES
  (1, 'Kimironko', 1),
  (2, 'Kacyiru', 1),
  (3, 'Kagarama', 2),
  (4, 'Kigabiro', 3);

INSERT INTO villages (id, name, sector_id) VALUES
  (1, 'Village A', 1),
  (2, 'Village B', 1),
  (3, 'Village C', 2),
  (4, 'Village D', 3),
  (5, 'Village E', 4);

INSERT INTO roles (id, name) VALUES
  (1, 'ADMIN'),
  (2, 'USER');

INSERT INTO users (id, full_name, email, province_id) VALUES
  (1, 'Alex N.', 'alex@example.com', 1),
  (2, 'Beatrice K.', 'beatrice@example.com', 2);

INSERT INTO user_profiles (id, phone, address, user_id) VALUES
  (1, '+250788000001', 'Kimironko, Kigali', 1),
  (2, '+250788000002', 'Rwamagana, Eastern', 2);

INSERT INTO user_roles (user_id, role_id) VALUES
  (1, 1),
  (1, 2),
  (2, 2);

INSERT INTO vehicles (id, plate_number, owner_name, phone) VALUES
  (1, 'RAC123A', 'Alex N.', '+250788000001'),
  (2, 'RAB456B', 'Beatrice K.', '+250788000002');

INSERT INTO bookings (id, vehicle_id, village_id, start_time, end_time, status) VALUES
  (1, 1, 2, '2026-03-12 08:00:00', '2026-03-12 10:00:00', 'ACTIVE'),
  (2, 2, 4, '2026-03-12 09:00:00', '2026-03-12 12:00:00', 'ACTIVE');
