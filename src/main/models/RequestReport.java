
package main.models;

public class RequestReport {
    private String reportType;
    private int completedCount;
    
    public RequestReport(String reportType, int completedCount){
        this.reportType = reportType;
        this.completedCount = completedCount;
    }
    
    public String getReportType(){
        return reportType;
    }
    
    public int getCompletedCount(){
        return completedCount;
    }
}
