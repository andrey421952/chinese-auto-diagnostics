package com.autodiag;

import com.autodiag.model.ErrorCode;
import com.autodiag.repository.ErrorCodeRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class ErrorCodeRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private ErrorCodeRepository errorCodeRepository;

    @Test
    void testFindByCodeAndBrand() {
        ErrorCode code = new ErrorCode();
        code.setCode("P0301");
        code.setBrand("HAVAL");
        code.setDescriptionRu("Test description");
        entityManager.persist(code);
        entityManager.flush();

        Optional<ErrorCode> found = errorCodeRepository.findByCodeAndBrandIgnoreCase("P0301", "HAVAL");

        assertTrue(found.isPresent());
        assertEquals("P0301", found.get().getCode());
        assertEquals("HAVAL", found.get().getBrand());
    }

    @Test
    void testFindByCodeAndBrandIsNull() {
        ErrorCode code = new ErrorCode();
        code.setCode("P0420");
        code.setBrand(null);
        code.setDescriptionRu("Generic test description");
        entityManager.persist(code);
        entityManager.flush();

        Optional<ErrorCode> found = errorCodeRepository.findByCodeAndBrandIsNull("P0420");

        assertTrue(found.isPresent());
        assertEquals("P0420", found.get().getCode());
        assertNull(found.get().getBrand());
    }

    @Test
    void testFindByBrand() {
        ErrorCode code1 = new ErrorCode();
        code1.setCode("P0301");
        code1.setBrand("HAVAL");
        code1.setDescriptionRu("HAVAL code 1");

        ErrorCode code2 = new ErrorCode();
        code2.setCode("P0302");
        code2.setBrand("HAVAL");
        code2.setDescriptionRu("HAVAL code 2");

        entityManager.persist(code1);
        entityManager.persist(code2);
        entityManager.flush();

        List<ErrorCode> found = errorCodeRepository.findByBrandIgnoreCase("HAVAL");

        assertEquals(2, found.size());
    }

    @Test
    void testFindByCodeStartingWith() {
        ErrorCode code1 = new ErrorCode();
        code1.setCode("P0301");
        code1.setDescriptionRu("Code 1");

        ErrorCode code2 = new ErrorCode();
        code2.setCode("P0302");
        code2.setDescriptionRu("Code 2");

        ErrorCode code3 = new ErrorCode();
        code3.setCode("P0420");
        code3.setDescriptionRu("Code 3");

        entityManager.persist(code1);
        entityManager.persist(code2);
        entityManager.persist(code3);
        entityManager.flush();

        List<ErrorCode> found = errorCodeRepository.findByCodeStartingWith("P03");

        assertEquals(2, found.size());
    }

    @Test
    void testFindBySeverity() {
        ErrorCode code1 = new ErrorCode();
        code1.setCode("P0301");
        code1.setSeverity("HIGH");
        code1.setDescriptionRu("High severity");

        ErrorCode code2 = new ErrorCode();
        code2.setCode("P0442");
        code2.setSeverity("LOW");
        code2.setDescriptionRu("Low severity");

        entityManager.persist(code1);
        entityManager.persist(code2);
        entityManager.flush();

        List<ErrorCode> found = errorCodeRepository.findBySeverity("HIGH");

        assertEquals(1, found.size());
        assertEquals("HIGH", found.get(0).getSeverity());
    }
}