package com.autodiag.config;

import com.autodiag.model.ErrorCode;
import com.autodiag.repository.ErrorCodeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final ErrorCodeRepository errorCodeRepository;

    @Override
    public void run(String... args) throws Exception {
        log.info("Инициализация базы данных...");

        // Проверяем, есть ли уже данные
        if (errorCodeRepository.count() > 0) {
            log.info("База данных уже содержит {} записей", errorCodeRepository.count());
            return;
        }

        log.info("Добавление кодов ошибок...");

        // Базовые коды
        saveErrorCode(null, "P0300", "Обнаружены пропуски зажигания", "Свечи, катушки, топливо, компрессия", "Проверьте свечи, катушки, давление топлива", "HIGH", "Engine");
        saveErrorCode(null, "P0301", "Пропуски зажигания цилиндр 1", "Свеча, катушка, форсунка цилиндра 1", "Поменяйте свечу, катушку, проверьте форсунку", "HIGH", "Engine");
        saveErrorCode(null, "P0302", "Пропуски зажигания цилиндр 2", "Свеча, катушка, форсунка цилиндра 2", "Поменяйте свечу, катушку, проверьте форсунку", "HIGH", "Engine");
        saveErrorCode(null, "P0303", "Пропуски зажигания цилиндр 3", "Свеча, катушка, форсунка цилиндра 3", "Поменяйте свечу, катушку, проверьте форсунку", "HIGH", "Engine");
        saveErrorCode(null, "P0304", "Пропуски зажигания цилиндр 4", "Свеча, катушка, форсунка цилиндра 4", "Поменяйте свечу, катушку, проверьте форсунку", "HIGH", "Engine");
        saveErrorCode(null, "P0171", "Слишком бедная смесь", "Подсос воздуха, низкое давление топлива, грязный MAF", "Проверьте на подсос, давление топлива, очистите MAF", "MEDIUM", "Engine");
        saveErrorCode(null, "P0172", "Слишком богатая смесь", "Высокое давление топлива, текут форсунки, забит воздушный фильтр", "Проверьте давление топлива, форсунки, замените воздушный фильтр", "MEDIUM", "Engine");
        saveErrorCode(null, "P0335", "Неисправность датчика коленвала", "Неисправен датчик CKP, проблемы с проводкой", "Проверьте зазор датчика, проводку, замените CKP", "CRITICAL", "Engine");
        saveErrorCode(null, "P0340", "Неисправность датчика распредвала", "Неисправен датчик CMP, обрыв цепи", "Проверьте проводку, питание 5V, замените CMP", "HIGH", "Engine");
        saveErrorCode(null, "P0420", "Эффективность катализатора ниже порога", "Неисправен катализатор, старые лямбда-зонды, пропуски зажигания", "Проверьте температуру катализатора, замените лямбда-зонды, замените катализатор", "HIGH", "Engine");
        saveErrorCode(null, "P0442", "Малая утечка EVAP", "Незакрытый колпачок бензобака, трещина в шланге", "Затяните колпачок, проверьте шланги", "LOW", "EVAP");

        // Коды HAVAL
        saveErrorCode("HAVAL", "P0010", "Цепь VVT впуска - неисправность", "Обрыв цепи, короткое замыкание, загрязнение соленоида", "Проверьте проводку, промойте соленоид, проверьте давление масла", "HIGH", "Engine");
        saveErrorCode("HAVAL", "P0011", "Положение распредвала - слишком раннее", "Загрязнение масляных каналов, неверное масло", "Замените масло, промойте соленоид", "HIGH", "Engine");
        saveErrorCode("HAVAL", "P0016", "Несоответствие положения валов", "Растяжение цепи ГРМ, неправильная установка", "Проверьте метки ГРМ, замените цепь ГРМ", "CRITICAL", "Engine");

        // Коды CHERY
        saveErrorCode("CHERY", "P0010", "Цепь VVT впуска - неисправность", "Обрыв цепи, короткое замыкание", "Проверьте проводку, промойте соленоид", "HIGH", "Engine");
        saveErrorCode("CHERY", "P0011", "Положение распредвала - слишком раннее", "Загрязнение масляных каналов", "Замените масло, промойте соленоид", "HIGH", "Engine");

        // Коды GEELY
        saveErrorCode("GEELY", "P0010", "Цепь VVT впуска - неисправность", "Обрыв цепи, короткое замыкание", "Проверьте проводку, промойте соленоид", "HIGH", "Engine");
        saveErrorCode("GEELY", "P0011", "Положение распредвала - слишком раннее", "Загрязнение масляных каналов", "Замените масло, промойте соленоид", "HIGH", "Engine");

        // Коды CHANGAN
        saveErrorCode("CHANGAN", "P0010", "Цепь VVT впуска - неисправность", "Обрыв цепи, короткое замыкание", "Проверьте проводку, промойте соленоид", "HIGH", "Engine");

        // Коды GWM
        saveErrorCode("GWM", "P0010", "Цепь VVT впуска - неисправность", "Обрыв цепи, короткое замыкание", "Проверьте проводку, промойте соленоид", "HIGH", "Engine");

        log.info("База данных инициализирована. Добавлено {} записей", errorCodeRepository.count());
    }

    private void saveErrorCode(String brand, String code, String description, String causes, String recommendations, String severity, String system) {
        ErrorCode errorCode = new ErrorCode();
        errorCode.setCode(code);
        errorCode.setBrand(brand);
        errorCode.setDescriptionRu(description);
        errorCode.setPossibleCausesRu(causes);
        errorCode.setRecommendationsRu(recommendations);
        errorCode.setSeverity(severity);
        errorCode.setSystem(system);
        errorCodeRepository.save(errorCode);
    }
}