CREATE TABLE IF NOT EXISTS venues (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    venue_name VARCHAR(255) NOT NULL,
    address VARCHAR(255) NOT NULL,
    latitude DECIMAL(10, 8),
    longitude DECIMAL(11, 8),
    map_url TEXT
    );

CREATE TABLE IF NOT EXISTS users (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    first_name VARCHAR(255) NOT NULL,
    last_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    phone VARCHAR(50) NOT NULL,
    is_enabled BOOLEAN DEFAULT FALSE,
    user_role VARCHAR(50) NOT NULL,
    created TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    );

CREATE TABLE IF NOT EXISTS venue_zones (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    zone_name VARCHAR(255) NOT NULL,
    venue_id UUID,
    CONSTRAINT fk_venue_zone_venue
    FOREIGN KEY (venue_id)
    REFERENCES venues(id)
    ON DELETE CASCADE
    );

CREATE TABLE IF NOT EXISTS concerts (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    concert_name VARCHAR(255) NOT NULL,
    description TEXT NOT NULL,
    event_time TIMESTAMP NOT NULL,
    status VARCHAR(50) NOT NULL,
    venue_id UUID,
    CONSTRAINT fk_concert_venue
    FOREIGN KEY (venue_id)
    REFERENCES venues(id)
    ON DELETE SET NULL
    );

CREATE TABLE IF NOT EXISTS sectors (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    sector_name VARCHAR(255),
    capacity INTEGER NOT NULL,
    rows_count INTEGER,
    seat_per_row INTEGER,
    price DECIMAL(19, 2) NOT NULL,
    is_seated BOOLEAN DEFAULT FALSE,
    zone_id UUID,
    CONSTRAINT fk_sector_zone
    FOREIGN KEY (zone_id)
    REFERENCES venue_zones(id)
    ON DELETE CASCADE
    );

CREATE TABLE IF NOT EXISTS seat (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    row_number INTEGER NOT NULL,
    seat_number INTEGER NOT NULL,
    price DECIMAL(19, 2) NOT NULL,
    seat_status VARCHAR(50),
    concert_id UUID,
    sector_id UUID,
    CONSTRAINT fk_seat_concert
    FOREIGN KEY (concert_id)
    REFERENCES concerts(id)
    ON DELETE CASCADE,
    CONSTRAINT fk_seat_sector
    FOREIGN KEY (sector_id)
    REFERENCES sectors(id)
    ON DELETE CASCADE
    );

CREATE TABLE IF NOT EXISTS booking (
                                       id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    total_amount DECIMAL(19, 2) NOT NULL,
    payment_type VARCHAR(50) NOT NULL,
    booking_status VARCHAR(50) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    expires_at TIMESTAMP,
    transaction_id VARCHAR(255) UNIQUE,
    concert_id UUID,
    user_id UUID,
    CONSTRAINT fk_booking_concert
    FOREIGN KEY (concert_id)
    REFERENCES concerts(id),
    CONSTRAINT fk_booking_user
    FOREIGN KEY (user_id)
    REFERENCES users(id)
    );

CREATE TABLE IF NOT EXISTS ticket (
                                      id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    ticket_number VARCHAR(255) UNIQUE NOT NULL,
    attendance_age INTEGER,
    booking_id UUID NOT NULL,
    seat_id UUID NOT NULL UNIQUE,
    issued_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_ticket_booking
    FOREIGN KEY (booking_id)
    REFERENCES booking(id)
    ON DELETE CASCADE,
    CONSTRAINT fk_ticket_seat
    FOREIGN KEY (seat_id)
    REFERENCES seat(id)
    );

CREATE TABLE IF NOT EXISTS users_tokens (
                                            id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    token VARCHAR(255) UNIQUE NOT NULL,
    token_type VARCHAR(50) NOT NULL,
    user_id UUID NOT NULL UNIQUE,
    expiry_Data TIMESTAMP NOT NULL,
    CONSTRAINT fk_token_user
    FOREIGN KEY (user_id)
    REFERENCES users(id)
    ON DELETE CASCADE
    );

-- 3. Many-to-Many Əlaqə Cədvəlləri
CREATE TABLE IF NOT EXISTS users_favorites (
                                               user_id UUID,
                                               concert_id UUID,
                                               PRIMARY KEY (user_id, concert_id),
    CONSTRAINT fk_fav_user
    FOREIGN KEY (user_id)
    REFERENCES users(id)
    ON DELETE CASCADE,
    CONSTRAINT fk_fav_concert
    FOREIGN KEY (concert_id)
    REFERENCES concerts(id)
    ON DELETE CASCADE
    );

CREATE TABLE IF NOT EXISTS booking_seats (
                                             booking_id UUID,
                                             seat_id UUID,
                                             PRIMARY KEY (booking_id, seat_id),
    CONSTRAINT fk_bs_booking
    FOREIGN KEY (booking_id)
    REFERENCES booking(id)
    ON DELETE CASCADE,
    CONSTRAINT fk_bs_seat
    FOREIGN KEY (seat_id)
    REFERENCES seat(id)
    ON DELETE CASCADE
    );