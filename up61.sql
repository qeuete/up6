	-- ============
	--   З А Л Ы
	-- ============
	CREATE TABLE halls (
	    id SERIAL PRIMARY KEY,
	    name VARCHAR(100) NOT NULL UNIQUE,
	    deleted BOOLEAN DEFAULT FALSE
	);
	
	-- ==================
	--   О Ф И Ц И А Н Т Ы
	-- ==================
	CREATE TABLE waiters (
	    id SERIAL PRIMARY KEY,
	    full_name VARCHAR(150) NOT NULL UNIQUE,
	    deleted BOOLEAN DEFAULT FALSE
	);
	
	-- ====================
	--    С Т О Л И К И
	-- ====================
	CREATE TABLE tables_restaurant (
	    id SERIAL PRIMARY KEY,
	    table_number VARCHAR(20) NOT NULL UNIQUE,
	    seats INTEGER NOT NULL CHECK (seats > 0),
	    hall_id INTEGER REFERENCES halls(id) ON DELETE SET NULL,
	    waiter_id INTEGER REFERENCES waiters(id) ON DELETE SET NULL,
	    deleted BOOLEAN DEFAULT FALSE
	);
	
	-- ====================
	--     К Л И Е Н Т Ы
	-- ====================
	CREATE TABLE clients (
	    id SERIAL PRIMARY KEY,
	    last_name VARCHAR(100) NOT NULL,
	    first_name VARCHAR(100) NOT NULL,
	    middle_name VARCHAR(100),
	    phone VARCHAR(20) UNIQUE NOT NULL,
	    deleted BOOLEAN DEFAULT FALSE
	);
	
	-- ===========================
	--     Б Р О Н И Р О В А Н И Я
	-- ===========================
	CREATE TABLE reservations (
	    id SERIAL PRIMARY KEY,
	    client_id INTEGER NOT NULL REFERENCES clients(id) ON DELETE CASCADE,
	    table_id INTEGER NOT NULL REFERENCES tables_restaurant(id) ON DELETE CASCADE,
	    start_time TIMESTAMP NOT NULL,
	    end_time TIMESTAMP NOT NULL,
	    guests_count INTEGER CHECK (guests_count > 0),
	    status VARCHAR(20) DEFAULT 'BOOKED', -- BOOKED / COMPLETED / CANCELED
	    deleted BOOLEAN DEFAULT FALSE
	);
	
	-- ====================
	--       Р О Л И
	-- ====================
	CREATE TABLE roles (
	    id SERIAL PRIMARY KEY,
	    name VARCHAR(50) UNIQUE NOT NULL
	);
	
	-- ======================
	--      П О Л Ь З О В А Т Е Л И
	-- ======================
	CREATE TABLE users (
	    id SERIAL PRIMARY KEY,
	    username VARCHAR(100) UNIQUE NOT NULL,
	    password VARCHAR(255) NOT NULL,
	    active BOOLEAN DEFAULT TRUE,
	    role_id INTEGER REFERENCES roles(id),
	    last_activity TIMESTAMP
	);
	
	ALTER TABLE clients ADD COLUMN hall_id INTEGER REFERENCES halls(id);
	ALTER TABLE roles ADD COLUMN deleted boolean DEFAULT false;

	
	-- =============================
	--    Д А Н Н Ы Е   Д Л Я   З А П О Л Н Е Н И Я
	-- =============================
	
	-- Залы
	INSERT INTO halls (name) VALUES
	('Основной'),
	('VIP'),
	('Летняя веранда');
	
	-- Официанты
	INSERT INTO waiters (full_name) VALUES
	('Иванов Пётр Сергеевич'),
	('Смирнова Анна Дмитриевна');
	
	-- Столики
	INSERT INTO tables_restaurant (table_number, seats, hall_id, waiter_id)
	VALUES
	('A1', 4, 1, 1),
	('A2', 2, 1, 2),
	('B1', 6, 2, 1),
	('C1', 4, 3, 2);
	
	-- Клиенты
	INSERT INTO clients (last_name, first_name, middle_name, phone)
	VALUES
	('Петров', 'Илья', 'Андреевич', '+79990001122'),
	('Сидорова', 'Марина', 'Павловна', '+79993334455'),
	('Ахметов', 'Ренат', 'Ильдарович', '+79992225544');
	
	-- Бронирования
	INSERT INTO reservations (client_id, table_id, start_time, end_time, guests_count)
	VALUES
	(1, 1, '2025-01-15 18:00', '2025-01-15 20:00', 3),
	(2, 2, '2025-01-16 19:30', '2025-01-16 21:00', 2),
	(3, 3, '2025-01-17 17:00', '2025-01-17 19:00', 5);
	
	-- Роли
	INSERT INTO roles(name) VALUES
	('ADMIN'),
	('MANAGER'),
	('WAITER');
	
	select * from Users
	select * from halls
	select * from waiters
	select * from reservations
	select * from tables_restaurant
	select * from clients