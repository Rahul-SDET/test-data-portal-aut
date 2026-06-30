package com.rahul.sdet.aut.repository;

import com.rahul.sdet.aut.domain.TestRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;
import org.springframework.data.jpa.repository.Query;

public interface TestRecordRepository extends JpaRepository<TestRecord, Long> {

    List<TestRecord> findByStatus(String status);

    List<TestRecord> findByOwner(String owner);

    @Query("SELECT r FROM TestRecord r WHERE LOWER(r.recordName) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<TestRecord> searchByName(@Param("keyword") String keyword);
}
