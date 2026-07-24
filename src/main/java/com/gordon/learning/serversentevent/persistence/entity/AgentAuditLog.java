package com.gordon.learning.serversentevent.persistence.entity;

import com.gordon.learning.serversentevent.enums.AuditLogStatusType;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "agent_audit_log")
public class AgentAuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private LocalDateTime dateTime;

    private AuditLogStatusType statusType;

    @Column(columnDefinition = "TEXT")
    private String originCode;

    @Column(columnDefinition = "TEXT")
    private String aiResponse;

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public AuditLogStatusType getStatusType() {
        return statusType;
    }

    public String getOriginCode() {
        return originCode;
    }

    public String getAiResponse() {
        return aiResponse;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public void setStatusType(AuditLogStatusType statusType) {
        this.statusType = statusType;
    }

    public void setOriginCode(String originCode) {
        this.originCode = originCode;
    }

    public void setAiResponse(String aiResponse) {
        this.aiResponse = aiResponse;
    }
}
