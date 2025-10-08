-- Sample data for manual import into homestay_db
USE homestay_db;

-- Make inserts idempotent by using INSERT ... ON DUPLICATE KEY UPDATE

INSERT INTO cities (id, name, created_at, updated_at) VALUES
(1, 'Hanoi', NOW(), NOW()),
(2, 'Ho Chi Minh City', NOW(), NOW()),
(3, 'Da Nang', NOW(), NOW())
ON DUPLICATE KEY UPDATE name=VALUES(name), updated_at=VALUES(updated_at);

INSERT INTO homestays (id, name, city_id, bedrooms, price, bathrooms, description, created_at, updated_at) VALUES
(1, 'Cozy Old Quarter Studio', 1, 1, 15.00, 1, 'Small cozy studio in the Old Quarter, near Hoan Kiem Lake.', NOW(), NOW()),
(2, 'Modern Apartment District 1', 2, 2, 35.50, 1, 'Bright modern apartment in central District 1, close to shops.', NOW(), NOW()),
(3, 'Beachside Bungalow', 3, 3, 60.00, 2, 'Wooden bungalow with sea view, 5 minutes from the beach.', NOW(), NOW())
ON DUPLICATE KEY UPDATE name=VALUES(name), city_id=VALUES(city_id), bedrooms=VALUES(bedrooms), price=VALUES(price), bathrooms=VALUES(bathrooms), description=VALUES(description), updated_at=VALUES(updated_at);

-- End of sample data
