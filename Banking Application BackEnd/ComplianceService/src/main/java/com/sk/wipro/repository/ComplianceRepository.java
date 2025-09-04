package com.sk.wipro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sk.wipro.entity.ComplianceIssue;

@Repository
public interface ComplianceRepository extends JpaRepository<ComplianceIssue, Long> {
}
