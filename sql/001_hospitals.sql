CREATE TABLE IF NOT EXISTS hospitals (
  hospital_id INT AUTO_INCREMENT PRIMARY KEY,
  hospital_name VARCHAR(200) NOT NULL,
  destination_id INT NOT NULL,
  address VARCHAR(500) NOT NULL,
  contact_number VARCHAR(50),
  website_url VARCHAR(500),
  emergency_services_available BOOLEAN NULL,
  status ENUM('ACTIVE','INACTIVE') NOT NULL DEFAULT 'ACTIVE',
  CONSTRAINT fk_hospital_destination FOREIGN KEY (destination_id) REFERENCES destinations(destination_id)
);

CREATE TABLE IF NOT EXISTS hospital_hotels (
  hospital_id INT NOT NULL,
  hotel_id INT NOT NULL,
  distance_km DECIMAL(8,2) NOT NULL,
  PRIMARY KEY(hospital_id,hotel_id),
  CONSTRAINT fk_hh_hospital FOREIGN KEY(hospital_id) REFERENCES hospitals(hospital_id),
  CONSTRAINT fk_hh_hotel FOREIGN KEY(hotel_id) REFERENCES hotels(hotel_id)
);
