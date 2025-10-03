-- Tworzenie tabeli users
CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL
);

-- Tworzenie tabeli books
CREATE TABLE IF NOT EXISTS books (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(255) NOT NULL,
    isbn VARCHAR(13),
    description TEXT,
    price DECIMAL(10,2) NOT NULL,
    stock INTEGER NOT NULL
);

-- Dane inicjalizacyjne dla tabeli books
INSERT INTO books (title, author, isbn, description, price, stock) VALUES
('Java: The Complete Reference', 'Herbert Schildt', '9780071808552', 'Comprehensive guide to Java programming', 59.99, 15),
('Spring Boot in Action', 'Craig Walls', '9781617292545', 'Learn Spring Boot framework', 45.99, 20),
('Clean Code', 'Robert C. Martin', '9780132350884', 'A handbook of agile software craftsmanship', 42.99, 12),
('Design Patterns', 'Gang of Four', '9780201633610', 'Elements of reusable object-oriented software', 54.99, 8),
('Effective Java', 'Joshua Bloch', '9780134685991', 'Best practices for Java platform', 48.99, 18),
('Spring in Action', 'Craig Walls', '9781617294945', 'Complete guide to Spring framework', 52.99, 10),
('Microservices Patterns', 'Chris Richardson', '9781617294549', 'With examples in Java', 55.99, 7),
('Java Concurrency in Practice', 'Brian Goetz', '9780321349606', 'Essential guide to concurrent programming', 49.99, 14);
