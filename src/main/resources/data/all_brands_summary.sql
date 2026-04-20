-- src/main/resources/data/all_brands_summary.sql
-- Сводная информация по всем брендам для приложения

-- Бренды и их модели
CREATE TABLE IF NOT EXISTS brands (
    id INTEGER PRIMARY KEY,
    brand_name_ru TEXT NOT NULL,
    brand_name_en TEXT NOT NULL,
    country TEXT NOT NULL,
    models TEXT NOT NULL, -- JSON array of models
    years TEXT, -- JSON array of years
    engine_types TEXT, -- JSON array of engine types
    transmission_types TEXT -- JSON array of transmission types
);

-- Вставка данных по брендам
INSERT INTO brands (brand_name_ru, brand_name_en, country, models, years, engine_types, transmission_types) VALUES
('Чери', 'Chery', 'Китай', '["Tiggo 2", "Tiggo 4", "Tiggo 7", "Tiggo 8", "Tiggo 8 Pro", "Tiggo 8 Pro Max", "Arrizo 8", "Exeed LX", "Exeed TXL", "Exeed VX"]', '[2012,2013,2014,2015,2016,2017,2018,2019,2020,2021,2022,2023,2024]', '["1.5T", "1.6T", "2.0T", "2.0L", "1.5L"]', '["6MT", "CVT025", "7DCT", "8AT"]'),

('Омода', 'Omoda', 'Китай', '["C5", "S5", "E5"]', '[2023,2024]', '["1.5T", "1.6T"]', '["7DCT", "CVT"]'),

('Джико', 'Jaecoo', 'Китай', '["J7", "J8"]', '[2023,2024]', '["1.6T", "2.0T"]', '["7DCT", "8AT"]'),

('Чанган', 'Changan', 'Китай', '["CS35", "CS35 Plus", "CS55", "CS55 Plus", "CS75", "CS75 Plus", "CS95", "UNI-T", "UNI-K", "UNI-V", "Alsvin", "Eado"]', '[2015,2016,2017,2018,2019,2020,2021,2022,2023,2024]', '["1.5T", "1.6L", "2.0T"]', '["5MT", "6MT", "6AT", "7DCT", "CVT"]'),

('Джили', 'Geely', 'Китай', '["MK", "Emgrand", "Emgrand X7", "Coolray", "Atlas", "Atlas Pro", "Tugella", "Monjaro"]', '[2016,2017,2018,2019,2020,2021,2022,2023,2024]', '["1.5T", "1.8T", "2.0T"]', '["6MT", "6AT", "7DCT"]'),

('Хавейл', 'Haval', 'Китай', '["H2", "H5", "H6", "H9", "F7", "F7x", "Jolion", "Dargo", "M6"]', '[2019,2020,2021,2022,2023,2024]', '["1.5T", "2.0T"]', '["6MT", "7DCT"]'),

('Грейт Вол', 'GWM', 'Китай', '["Hover", "Poer", "Wingle 5", "Wingle 7", "Tank 300", "Tank 500"]', '[2018,2019,2020,2021,2022,2023,2024]', '["2.0T", "2.4L", "3.0T V6"]', '["6MT", "8AT", "9AT"]'),

('Танк', 'Tank', 'Китай', '["Tank 300", "Tank 500"]', '[2022,2023,2024]', '["2.0T", "3.0T V6"]', '["8AT", "9AT"]'),

('Джетур', 'Jetour', 'Китай', '["X70 Plus", "X90 Plus", "Dashing"]', '[2023,2024]', '["1.5T", "1.6T"]', '["6MT", "7DCT"]'),

('Эксид', 'Exeed', 'Китай', '["LX", "TXL", "VX"]', '[2020,2021,2022,2023,2024]', '["1.6T", "2.0T"]', '["7DCT"]'),

('ДФМ', 'DFM', 'Китай', '["ix5", "ix7", "580", "500", "370"]', '[2018,2019,2020,2021,2022,2023,2024]', '["1.5T", "1.8L"]', '["5MT", "CVT"]'),

('ФАВ', 'FAW', 'Китай', '["Bestune T77", "Bestune T99", "Bestune B70"]', '[2019,2020,2021,2022,2023,2024]', '["1.5T", "2.0T"]', '["6MT", "7DCT"]'),

('БАИК', 'BAIC', 'Китай', '["X35", "X55", "U5 Plus"]', '[2020,2021,2022,2023,2024]', '["1.5T"]', '["6MT", "CVT"]'),

('Воях', 'Voyah', 'Китай', '["Free", "Dream", "Passion"]', '[2022,2023,2024]', '["EV", "EREV"]', '["Single Speed"]'),

('Лифан', 'Lifan', 'Китай', '["Solano", "X60", "X70", "Murano"]', '[2016,2017,2018,2019,2020]', '["1.5L", "1.8L"]', '["5MT", "CVT"]');