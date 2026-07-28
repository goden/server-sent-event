package com.gordon.learning.serversentevent.persistence.repository;

import com.gordon.learning.serversentevent.persistence.entity.AgentAuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AgentAuditLogRepository extends JpaRepository<AgentAuditLog, Integer> {
    List<AgentAuditLog> findByStatusOrderByCreatedAtDesc(String status);
}
