-- Starting set of photo locations in Bulgaria, picked by hand.
-- For lavender fields the coordinates are of the nearest town.

INSERT INTO location (name, latitude, longitude) VALUES
    ('Седемте рилски езера',               42.2025, 23.3150),
    ('Урдини езера',                       42.1900, 23.3400),
    ('Черни връх, Витоша',                 42.5636, 23.2786),
    ('Завоят на Арда',                     41.6687, 25.2427),
    ('Дяволският мост край Ардино',        41.6206, 25.1142),
    ('Лавандулови полета край Чирпан',     42.1998, 25.3244),
    ('Лавандулови полета край Казанлък',   42.6200, 25.4000),
    ('Лавандулови полета край Ген. Тошево', 43.7000, 28.0330),
    ('Ковачевица',                         41.6830, 23.8330),
    ('Широка лъка',                        41.6830, 24.5830),
    ('Жеравна',                            42.8330, 26.4570),
    ('Белоградчишки скали',                43.6208, 22.6850);

INSERT INTO tag (name) VALUES
    ('mountain'), ('lake'), ('river'), ('viewpoint'), ('bridge'),
    ('lavender'), ('village'), ('rocks');

INSERT INTO location_tag (location_id, tag_id)
SELECT l.id, t.id
FROM (VALUES
    ('Седемте рилски езера', 'mountain'),
    ('Седемте рилски езера', 'lake'),
    ('Урдини езера', 'mountain'),
    ('Урдини езера', 'lake'),
    ('Черни връх, Витоша', 'mountain'),
    ('Черни връх, Витоша', 'viewpoint'),
    ('Завоят на Арда', 'river'),
    ('Завоят на Арда', 'viewpoint'),
    ('Дяволският мост край Ардино', 'river'),
    ('Дяволският мост край Ардино', 'bridge'),
    ('Лавандулови полета край Чирпан', 'lavender'),
    ('Лавандулови полета край Казанлък', 'lavender'),
    ('Лавандулови полета край Ген. Тошево', 'lavender'),
    ('Ковачевица', 'village'),
    ('Ковачевица', 'mountain'),
    ('Широка лъка', 'village'),
    ('Широка лъка', 'mountain'),
    ('Жеравна', 'village'),
    ('Белоградчишки скали', 'rocks'),
    ('Белоградчишки скали', 'viewpoint')
) AS v (location_name, tag_name)
JOIN location l ON l.name = v.location_name
JOIN tag t ON t.name = v.tag_name;

INSERT INTO location_active_month (location_id, month)
SELECT l.id, v.month
FROM (VALUES
    ('Седемте рилски езера', 'JULY'),
    ('Седемте рилски езера', 'AUGUST'),
    ('Седемте рилски езера', 'SEPTEMBER'),
    ('Урдини езера', 'JULY'),
    ('Урдини езера', 'AUGUST'),
    ('Урдини езера', 'SEPTEMBER'),
    ('Черни връх, Витоша', 'JANUARY'),
    ('Черни връх, Витоша', 'FEBRUARY'),
    ('Черни връх, Витоша', 'JUNE'),
    ('Черни връх, Витоша', 'OCTOBER'),
    ('Завоят на Арда', 'APRIL'),
    ('Завоят на Арда', 'MAY'),
    ('Завоят на Арда', 'JUNE'),
    ('Завоят на Арда', 'OCTOBER'),
    ('Дяволският мост край Ардино', 'MAY'),
    ('Дяволският мост край Ардино', 'JUNE'),
    ('Дяволският мост край Ардино', 'OCTOBER'),
    ('Дяволският мост край Ардино', 'NOVEMBER'),
    ('Лавандулови полета край Чирпан', 'JUNE'),
    ('Лавандулови полета край Казанлък', 'JUNE'),
    ('Лавандулови полета край Ген. Тошево', 'JUNE'),
    ('Лавандулови полета край Ген. Тошево', 'JULY'),
    ('Ковачевица', 'MAY'),
    ('Ковачевица', 'OCTOBER'),
    ('Ковачевица', 'NOVEMBER'),
    ('Широка лъка', 'MAY'),
    ('Широка лъка', 'OCTOBER'),
    ('Широка лъка', 'DECEMBER'),
    ('Жеравна', 'MAY'),
    ('Жеравна', 'AUGUST'),
    ('Жеравна', 'OCTOBER'),
    ('Белоградчишки скали', 'MAY'),
    ('Белоградчишки скали', 'JUNE'),
    ('Белоградчишки скали', 'SEPTEMBER'),
    ('Белоградчишки скали', 'OCTOBER')
) AS v (location_name, month)
JOIN location l ON l.name = v.location_name;

INSERT INTO location_light (location_id, light_condition)
SELECT l.id, v.light_condition
FROM (VALUES
    ('Седемте рилски езера', 'GOLDEN_HOUR'),
    ('Седемте рилски езера', 'DAYLIGHT'),
    ('Урдини езера', 'GOLDEN_HOUR'),
    ('Урдини езера', 'DAYLIGHT'),
    ('Черни връх, Витоша', 'GOLDEN_HOUR'),
    ('Черни връх, Витоша', 'BLUE_HOUR'),
    ('Завоят на Арда', 'GOLDEN_HOUR'),
    ('Завоят на Арда', 'BLUE_HOUR'),
    ('Дяволският мост край Ардино', 'DAYLIGHT'),
    ('Дяволският мост край Ардино', 'NIGHT'),
    ('Лавандулови полета край Чирпан', 'GOLDEN_HOUR'),
    ('Лавандулови полета край Казанлък', 'GOLDEN_HOUR'),
    ('Лавандулови полета край Ген. Тошево', 'GOLDEN_HOUR'),
    ('Ковачевица', 'GOLDEN_HOUR'),
    ('Ковачевица', 'DAYLIGHT'),
    ('Широка лъка', 'GOLDEN_HOUR'),
    ('Широка лъка', 'BLUE_HOUR'),
    ('Жеравна', 'GOLDEN_HOUR'),
    ('Жеравна', 'DAYLIGHT'),
    ('Белоградчишки скали', 'GOLDEN_HOUR'),
    ('Белоградчишки скали', 'BLUE_HOUR')
) AS v (location_name, light_condition)
JOIN location l ON l.name = v.location_name;
