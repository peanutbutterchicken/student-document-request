
package main.controller;

import DAO.RequestDAO;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import main.models.Document;
import main.models.Request;


public class RequestController {
    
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
            List<Document> documents){
        
        String createdAt = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String updatedAt = createdAt;
        
        // to-do: input validation herer
        if(studentNo == null){
            throw new IllegalArgumentException("Student number cannot be empty!");
        }
        
        Request request = new Request(courseID, studentNo, birthDate, birthPlace, lastSemAttended, presentHomeAdd, nameOfSchoolLastAttended, addressOfSchoolLastAttended, studentStatusID, purposeID, createdAt, updatedAt, remarks, modeOfDelivery);
        RequestDAO requestDAO = new RequestDAO();
        requestDAO.addRequest(request, documents);
    }
}
