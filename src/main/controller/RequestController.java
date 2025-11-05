
package main.controller;

import DAO.RequestDAO;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import main.models.Document;
import main.models.Request;


public class RequestController {
    RequestDAO requestDAO = new RequestDAO();
            
public void createRequest(
            int courseID, 
            String studentNo, 
            String birthDate, 
            String birthPlace, 
            String lastSemAttended, 
            String presentHomeAdd, 
            String nameOfSchoolLastAttended, 
            String addressOfSchoolLastAttended, 
            int studentStatusID,
            int purposeID, 
            int modeOfDelivery,
            String remarks,
            String contactNo,
            List<Document> documents
        ){
        
        String createdAt = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String updatedAt = createdAt;
        
        // to-do: input validation herer
        if(studentNo == null){
            throw new IllegalArgumentException("Student number cannot be empty!");
        }
        
        Request request = new Request(courseID, studentNo, birthDate, birthPlace, lastSemAttended, presentHomeAdd, nameOfSchoolLastAttended, addressOfSchoolLastAttended, studentStatusID, purposeID, createdAt, updatedAt, remarks, modeOfDelivery, contactNo);
        requestDAO.addRequest(request, documents);
    }
    
    public String isRequestPaid(){
        // check status column if "AWAITING_PAYMENT"
        // proceed to payment modal
        // else
        // do nothing
        return "paid"; // or unpaid
    }
    
    public String getRequest(){
        if("unpaid".equals(isRequestPaid())){
            return "success";
        }
        
        return "failed";
    }
    
    public boolean AccountingUpdateRequestStatus(int id, String action){
        if(action.equalsIgnoreCase("verified")){
            return requestDAO.updateRequestStatus(3, id);
        }else if(action.equalsIgnoreCase("rejected")){
            return requestDAO.updateRequestStatus(4, id);
        }else{
            return false;
        }
    }
    
    public boolean AccountingNewRequestHistory(int requestId, String action, String notes){
        if(action.equalsIgnoreCase("verified")){
            return requestDAO.addRequestHistory(requestId, 3, notes);
        } else if(action.equalsIgnoreCase("rejected")){
            return requestDAO.addRequestHistory(requestId, 4, notes);
        } else {
            return false;
        }
    }
}
