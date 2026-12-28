-- Places
CREATE TABLE location (
    id        BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name      VARCHAR(200)     NOT NULL,
    latitude  DOUBLE PRECISION NOT NULL CHECK (latitude BETWEEN -90 AND 90),
    longitude DOUBLE PRECISION NOT NULL CHECK (longitude BETWEEN -180 AND 180)
);

CREATE TABLE tag (
    id   BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE location_tag (
    location_id BIGINT NOT NULL REFERENCES location (id) ON DELETE CASCADE,
    tag_id      BIGINT NOT NULL REFERENCES tag (id),
    PRIMARY KEY (location_id, tag_id)
);

CREATE TABLE location_active_month (
    location_id BIGINT      NOT NULL REFERENCES location (id) ON DELETE CASCADE,
    month       VARCHAR(20) NOT NULL CHECK (month IN (
        'JANUARY', 'FEBRUARY', 'MARCH', 'APRIL', 'MAY', 'JUNE',
        'JULY', 'AUGUST', 'SEPTEMBER', 'OCTOBER', 'NOVEMBER', 'DECEMBER')),
    PRIMARY KEY (location_id, month)
);

CREATE TABLE location_light (
    location_id     BIGINT      NOT NULL REFERENCES location (id) ON DELETE CASCADE,
    light_condition VARCHAR(20) NOT NULL CHECK (light_condition IN (
        'GOLDEN_HOUR', 'BLUE_HOUR', 'DAYLIGHT', 'NIGHT')),
    PRIMARY KEY (location_id, light_condition)
);

-- Gear
CREATE TABLE equipment (
    id        BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name      VARCHAR(200) NOT NULL,
    ownership VARCHAR(20)  NOT NULL CHECK (ownership IN ('OWNED', 'BORROWED')),
    status    VARCHAR(30)  NOT NULL CHECK (status IN (
        'AVAILABLE', 'PACKED_FOR_SHOOT', 'RENTED_OUT', 'IN_SERVICE', 'RETURNED_TO_OWNER'))
);

CREATE TABLE loan (
    id           BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    equipment_id BIGINT       NOT NULL REFERENCES equipment (id),
    borrower     VARCHAR(200) NOT NULL,
    lent_at      DATE         NOT NULL,
    due_date     DATE         NOT NULL,
    returned_at  DATE,
    CHECK (due_date >= lent_at)
);

-- One item can have only one open loan at a time
CREATE UNIQUE INDEX one_open_loan_per_item ON loan (equipment_id) WHERE returned_at IS NULL;

-- Shoot sessions
CREATE TABLE shoot_session (
    id          BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    location_id BIGINT NOT NULL REFERENCES location (id),
    shoot_date  DATE   NOT NULL
);

CREATE TABLE session_equipment (
    session_id   BIGINT NOT NULL REFERENCES shoot_session (id) ON DELETE CASCADE,
    equipment_id BIGINT NOT NULL REFERENCES equipment (id),
    PRIMARY KEY (session_id, equipment_id)
);
