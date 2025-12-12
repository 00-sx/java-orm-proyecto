package com.sportbemy.exe.Repository;

import com.sportbemy.exe.Entity.AdministrativeRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface AdministrativeRecordRepository extends JpaRepository<AdministrativeRecord, Long>, JpaSpecificationExecutor<AdministrativeRecord> {
    long countByStatus(String status);
    
    @Query("SELECT COUNT(DISTINCT a.user) FROM AdministrativeRecord a WHERE a.user IS NOT NULL")
    long countDistinctUsers();
}
