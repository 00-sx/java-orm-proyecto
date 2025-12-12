package com.sportbemy.exe.Repository;

import com.sportbemy.exe.Entity.FinancialMovement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface FinancialMovementRepository extends JpaRepository<FinancialMovement, Long>, JpaSpecificationExecutor<FinancialMovement> {
    @Query("SELECT COALESCE(SUM(f.amount), 0.0) FROM FinancialMovement f WHERE f.type = :type")
    Double sumByType(@Param("type") String type);
}