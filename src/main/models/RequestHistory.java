
package main.models;

public class RequestHistory {
    int id;
    int requestId;
    String changedBy;
    String createdAt;
    String note;
    int requestStatusId;
    
    String changedByRoleAndName;
    String requestStatusType;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getRequestId() {
        return requestId;
    }

    public void setRequestId(int requestId) {
        this.requestId = requestId;
    }

    public String getChangedBy() {
        return changedBy;
    }

    public void setChangedBy(String changedBy) {
        this.changedBy = changedBy;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public int getRequestStatusId() {
        return requestStatusId;
    }

    public void setRequestStatusId(int requestStatusId) {
        this.requestStatusId = requestStatusId;
    }

    public String getChangedByRoleAndName() {
        return changedByRoleAndName;
    }

    public void setChangedByRoleAndName(String changedByRoleAndName) {
        this.changedByRoleAndName = changedByRoleAndName;
    }

    public String getRequestStatusType() {
        return requestStatusType;
    }

    public void setRequestStatusType(String requestStatusType) {
        this.requestStatusType = requestStatusType;
    }
    
}
