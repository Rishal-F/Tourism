-- Create database and tables for LocalTourismGuide
CREATE DATABASE IF NOT EXISTS localtourism;
USE localtourism;

CREATE TABLE IF NOT EXISTS users (
  user_id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(50),
  email VARCHAR(50) UNIQUE,
  password VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS places (
  place_id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(50),
  location VARCHAR(50),
  description TEXT,
  category VARCHAR(30)
);

CREATE TABLE IF NOT EXISTS bookings (
  booking_id INT AUTO_INCREMENT PRIMARY KEY,
  user_id INT,
  place_id INT,
  date DATE,
  status VARCHAR(20),
  FOREIGN KEY (user_id) REFERENCES users(user_id),
  FOREIGN KEY (place_id) REFERENCES places(place_id)
);

CREATE TABLE IF NOT EXISTS transport_pass (
  pass_id INT AUTO_INCREMENT PRIMARY KEY,
  user_id INT,
  type VARCHAR(30),
  validity DATE,
  FOREIGN KEY (user_id) REFERENCES users(user_id)
);

-- Sample data
INSERT INTO places (name, location, description, category) VALUES
('Central Park', 'Downtown', 'Large park with walking trails and lake.', 'Park'),
('City Museum', 'Old Town', 'Museum showcasing local history.', 'Museum'),
('Eiffel Tower Replica', 'North District', 'Stunning replica of the iconic Eiffel Tower standing 100 meters tall.', 'Landmark'),
('Sandy Beach Resort', 'Coastal Area', 'Beautiful sandy beach with water sports and resort facilities.', 'Beach'),
('Mountain Peak Trail', 'Mountain Range', 'Challenging hiking trail with panoramic views of the valley.', 'Nature'),
('Historic Cathedral', 'Old Town', 'Ancient cathedral dating back 500 years with stunning architecture.', 'Religious'),
('Botanical Gardens', 'West Side', 'Peaceful gardens with exotic plants and flowers from around the world.', 'Garden'),
('Adventure Zoo', 'Outskirts', 'Home to diverse wildlife with interactive exhibits and safaris.', 'Zoo'),
('Sunset Viewpoint', 'Hills', 'Perfect spot for watching sunset with romantic ambiance.', 'Scenic View'),
('Local Night Market', 'Downtown', 'Vibrant marketplace with local food, crafts, and entertainment.', 'Market'),
('Ancient Ruins', 'Eastern Valley', 'Archaeological site with well-preserved structures from ancient civilization.', 'Historical'),
('Waterfall Cave', 'Forest Area', 'Hidden cave behind a beautiful waterfall, great for exploration.', 'Nature');
