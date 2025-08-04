CREATE TABLE product (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(255) NOT NULL,
  price DECIMAL(10, 2) NOT NULL,
  status ENUM('A', 'R', 'S') NOT NULL DEFAULT 'A'
);

-- Insert example data
INSERT INTO product (name, price, status) VALUES
('Laptop Dell XPS 13', 1299.99, 'A'),
('Wireless Bluetooth Headphones', 89.95, 'A'),
('Gaming Mechanical Keyboard', 149.50, 'A'),
('USB-C Hub 7-in-1', 45.99, 'A'),
('Portable External Hard Drive 1TB', 79.99, 'A');
