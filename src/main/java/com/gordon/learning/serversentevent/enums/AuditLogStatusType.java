package com.gordon.learning.serversentevent.enums;

public enum AuditLogStatusType {

    SUCCESS(0, "成功生成"),
    INTERCEPTED(1, "資安攔截"),
    UNKNOWN(-9, "未知");

    private int status;
    private String description;

    AuditLogStatusType(int status, String description) {
        this.status = status;
        this.description = description;
    }

    public static AuditLogStatusType find(int type) {
        for (AuditLogStatusType statusType : AuditLogStatusType.values()) {
            if (statusType.status == type) {
                return statusType;
            }
        }
        return UNKNOWN;
    }

    public boolean isSuccess() {
        return this.status == AuditLogStatusType.SUCCESS.status;
    }

    public boolean isIntercepted() {
        return this.status == AuditLogStatusType.INTERCEPTED.status;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
