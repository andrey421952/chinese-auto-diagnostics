package com.autodiag.repository;

import com.autodiag.model.ErrorCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ErrorCodeRepository extends JpaRepository<ErrorCode, Long> {

    Optional<ErrorCode> findByCodeAndBrandIgnoreCase(String code, String brand);

    Optional<ErrorCode> findByCodeAndBrandIsNull(String code);

    List<ErrorCode> findByCodeStartingWith(String prefix);

    @Query("SELECT e FROM ErrorCode e WHERE e.code = :code AND (LOWER(e.brand) = LOWER(:brand) OR e.brand IS NULL) ORDER BY e.brand DESC")
    List<ErrorCode> findDiagnosisOrdered(@Param("code") String code, @Param("brand") String brand);

    List<ErrorCode> findByBrandIgnoreCase(String brand);

    List<ErrorCode> findBySeverity(String severity);
}