-- src/main/resources/data/obd_codes.sql
-- МИНИМАЛЬНАЯ РАБОЧАЯ ВЕРСИЯ

CREATE TABLE IF NOT EXISTS error_codes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(10) NOT NULL,
    brand VARCHAR(50),
    model_family VARCHAR(200),
    description_ru VARCHAR(500) NOT NULL,
    possible_causes_ru VARCHAR(1000),
    recommendations_ru VARCHAR(1000),
    severity VARCHAR(50),
    system VARCHAR(50)
);

-- Базовые коды ошибок
INSERT INTO error_codes (code, brand, description_ru, possible_causes_ru, recommendations_ru, severity, system) VALUES ('P0300', NULL, 'Обнаружены пропуски зажигания', 'Свечи, катушки, топливо, компрессия', 'Проверьте свечи, катушки, давление топлива', 'HIGH', 'Engine');
INSERT INTO error_codes (code, brand, description_ru, possible_causes_ru, recommendations_ru, severity, system) VALUES ('P0301', NULL, 'Пропуски зажигания цилиндр 1', 'Свеча, катушка, форсунка цилиндра 1', 'Поменяйте свечу, катушку, проверьте форсунку', 'HIGH', 'Engine');
INSERT INTO error_codes (code, brand, description_ru, possible_causes_ru, recommendations_ru, severity, system) VALUES ('P0302', NULL, 'Пропуски зажигания цилиндр 2', 'Свеча, катушка, форсунка цилиндра 2', 'Поменяйте свечу, катушку, проверьте форсунку', 'HIGH', 'Engine');
INSERT INTO error_codes (code, brand, description_ru, possible_causes_ru, recommendations_ru, severity, system) VALUES ('P0303', NULL, 'Пропуски зажигания цилиндр 3', 'Свеча, катушка, форсунка цилиндра 3', 'Поменяйте свечу, катушку, проверьте форсунку', 'HIGH', 'Engine');
INSERT INTO error_codes (code, brand, description_ru, possible_causes_ru, recommendations_ru, severity, system) VALUES ('P0304', NULL, 'Пропуски зажигания цилиндр 4', 'Свеча, катушка, форсунка цилиндра 4', 'Поменяйте свечу, катушку, проверьте форсунку', 'HIGH', 'Engine');
INSERT INTO error_codes (code, brand, description_ru, possible_causes_ru, recommendations_ru, severity, system) VALUES ('P0171', NULL, 'Слишком бедная смесь', 'Подсос воздуха, низкое давление топлива, грязный MAF', 'Проверьте на подсос, давление топлива, очистите MAF', 'MEDIUM', 'Engine');
INSERT INTO error_codes (code, brand, description_ru, possible_causes_ru, recommendations_ru, severity, system) VALUES ('P0172', NULL, 'Слишком богатая смесь', 'Высокое давление топлива, текут форсунки, забит воздушный фильтр', 'Проверьте давление топлива, форсунки, замените воздушный фильтр', 'MEDIUM', 'Engine');
INSERT INTO error_codes (code, brand, description_ru, possible_causes_ru, recommendations_ru, severity, system) VALUES ('P0335', NULL, 'Неисправность датчика коленвала', 'Неисправен датчик CKP, проблемы с проводкой', 'Проверьте зазор датчика, проводку, замените CKP', 'CRITICAL', 'Engine');
INSERT INTO error_codes (code, brand, description_ru, possible_causes_ru, recommendations_ru, severity, system) VALUES ('P0340', NULL, 'Неисправность датчика распредвала', 'Неисправен датчик CMP, обрыв цепи', 'Проверьте проводку, питание 5V, замените CMP', 'HIGH', 'Engine');
INSERT INTO error_codes (code, brand, description_ru, possible_causes_ru, recommendations_ru, severity, system) VALUES ('P0420', NULL, 'Эффективность катализатора ниже порога', 'Неисправен катализатор, старые лямбда-зонды, пропуски зажигания', 'Проверьте температуру катализатора, замените лямбда-зонды, замените катализатор', 'HIGH', 'Engine');
INSERT INTO error_codes (code, brand, description_ru, possible_causes_ru, recommendations_ru, severity, system) VALUES ('P0442', NULL, 'Малая утечка EVAP', 'Незакрытый колпачок бензобака, трещина в шланге', 'Затяните колпачок, проверьте шланги', 'LOW', 'EVAP');

-- Коды HAVAL
INSERT INTO error_codes (code, brand, model_family, description_ru, possible_causes_ru, recommendations_ru, severity, system) VALUES ('P0010', 'HAVAL', 'Jolion,F7,H6', 'Цепь VVT впуска - неисправность', 'Обрыв цепи, короткое замыкание, загрязнение соленоида', 'Проверьте проводку, промойте соленоид, проверьте давление масла', 'HIGH', 'Engine');
INSERT INTO error_codes (code, brand, model_family, description_ru, possible_causes_ru, recommendations_ru, severity, system) VALUES ('P0011', 'HAVAL', 'Jolion,F7,H6', 'Положение распредвала - слишком раннее', 'Загрязнение масляных каналов, неверное масло', 'Замените масло, промойте соленоид', 'HIGH', 'Engine');
INSERT INTO error_codes (code, brand, model_family, description_ru, possible_causes_ru, recommendations_ru, severity, system) VALUES ('P0016', 'HAVAL', 'Jolion,F7,H6', 'Несоответствие положения валов', 'Растяжение цепи ГРМ, неправильная установка', 'Проверьте метки ГРМ, замените цепь ГРМ', 'CRITICAL', 'Engine');

-- Коды CHERY
INSERT INTO error_codes (code, brand, model_family, description_ru, possible_causes_ru, recommendations_ru, severity, system) VALUES ('P0010', 'CHERY', 'Tiggo,Arrizo', 'Цепь VVT впуска - неисправность', 'Обрыв цепи, короткое замыкание', 'Проверьте проводку, промойте соленоид', 'HIGH', 'Engine');
INSERT INTO error_codes (code, brand, model_family, description_ru, possible_causes_ru, recommendations_ru, severity, system) VALUES ('P0011', 'CHERY', 'Tiggo,Arrizo', 'Положение распредвала - слишком раннее', 'Загрязнение масляных каналов', 'Замените масло, промойте соленоид', 'HIGH', 'Engine');

-- Коды GEELY
INSERT INTO error_codes (code, brand, model_family, description_ru, possible_causes_ru, recommendations_ru, severity, system) VALUES ('P0010', 'GEELY', 'Coolray,Atlas', 'Цепь VVT впуска - неисправность', 'Обрыв цепи, короткое замыкание', 'Проверьте проводку, промойте соленоид', 'HIGH', 'Engine');
INSERT INTO error_codes (code, brand, model_family, description_ru, possible_causes_ru, recommendations_ru, severity, system) VALUES ('P0011', 'GEELY', 'Coolray,Atlas', 'Положение распредвала - слишком раннее', 'Загрязнение масляных каналов', 'Замените масло, промойте соленоид', 'HIGH', 'Engine');

-- Коды CHANGAN
INSERT INTO error_codes (code, brand, model_family, description_ru, possible_causes_ru, recommendations_ru, severity, system) VALUES ('P0010', 'CHANGAN', 'CS35,CS55', 'Цепь VVT впуска - неисправность', 'Обрыв цепи, короткое замыкание', 'Проверьте проводку, промойте соленоид', 'HIGH', 'Engine');

-- Коды GWM/TANK
INSERT INTO error_codes (code, brand, model_family, description_ru, possible_causes_ru, recommendations_ru, severity, system) VALUES ('P0010', 'GWM', 'Poer,Tank300', 'Цепь VVT впуска - неисправность', 'Обрыв цепи, короткое замыкание', 'Проверьте проводку, промойте соленоид', 'HIGH', 'Engine');