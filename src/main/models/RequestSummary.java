
package main.models;

public class RequestSummary {
    private int id;
    private String studentNo;
    private String courseName;
    private String requestedDocuments; // concatenated string
    private String modeType;
    private String createdAt;
    private String requestStatus;
    
    public RequestSummary(int id, String studentNo, String courseName, String requestedDocuments,
                          String modeType, String createdAt, String requestStatus) {
        this.id = id;
        this.studentNo = studentNo;
        this.courseName = courseName;
        this.requestedDocuments = requestedDocuments;
        this.modeType = modeType;
        this.createdAt = createdAt;
        this.requestStatus = requestStatus;
    }
    
    public int getId() { return id; }
    public String getStudentNo() { return studentNo; }
    public String getCourseName() { return courseName; }
    public String getRequestedDocuments() { return requestedDocuments; }
    public String getModeType() { return modeType; }
    public String getCreatedAt() { return createdAt; }
    public String getRequestStatus() { return requestStatus; }
}
