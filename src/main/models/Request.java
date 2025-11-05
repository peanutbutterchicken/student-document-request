/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main.models;

import java.util.List;

/**
 *
 * @author markj
 */
public class Request {
    private int ID;
    private int userID;
    private int courseID;
    private int requestStatusID;
    private int studentStatusID;
    private int purposeID;
    
    private String studentNo;
    private String birthDate;
    private String birthPlace;
    private String lastSemAttended;
    private String presentHomeAdd;
    private String nameOfSchoolLastAttended;
    private String addressOfSchoolLastAttended;
    private String remarks;
    private int modeOfDelivery;
    private String contactNo;
    
    private String createdAt;
    private String updatedAt;
    
    private String fullName;
    private String courseName;
    private String requestStatus;
    private String studentStatus;
    private String purposeType;
    private String modeOfDeliveryType;
    private List<Document> documents;
    
    public Request(){
        
    }
    
    public Request(int courseID, String studentNo, String birthDate, String birtPlace, String lastSemAttended, String presentHomeAdd, String nameOfSchoolLastAttended, String addressOfSchoolLastAttended, int studentStatusID, int purposeID, String createdAt, String updatedAt, String remarks, int modeOfDelivery, String contactNo) {
        this.courseID = courseID;
        this.studentNo = studentNo;
        this.birthDate = birthDate;
        this.birthPlace = birtPlace;
        this.lastSemAttended = lastSemAttended;
        this.presentHomeAdd = presentHomeAdd;
        this.nameOfSchoolLastAttended = nameOfSchoolLastAttended;
        this.addressOfSchoolLastAttended = addressOfSchoolLastAttended;
        this.studentStatusID = studentStatusID;
        this.purposeID = purposeID;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.remarks = remarks;
        this.contactNo = contactNo;
        this.modeOfDelivery = modeOfDelivery;
    }
    
    public Request(int id, int userId, int requestStatusId, int courseId, String studentNo, String bDate, String bPlace, String lastSemAttended, String presentHomeAdd, String nameofSchoolLast, String addressOfSchoolLast, int studentStatusId, int purposeId, String createdAt, String updatedAt, String remarks, int modeOfDeliveryId){
        this.ID = id;
        this.userID = userId;
        this.requestStatusID = requestStatusId;
        this.courseID = courseId;
        this.studentNo = studentNo;
        this.birthDate = bDate;
        this.birthPlace = bPlace;
        this.lastSemAttended = lastSemAttended;
        this.presentHomeAdd = presentHomeAdd;
        this.nameOfSchoolLastAttended = nameofSchoolLast;
        this.addressOfSchoolLastAttended = addressOfSchoolLast;
        this.studentStatusID = studentStatusId;
        this.purposeID = purposeId;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.remarks = remarks;
        this.modeOfDelivery = modeOfDeliveryId;
    }

    public int getModeOfDelivery() {
        return modeOfDelivery;
    }

    public void setModeOfDelivery(int modeOfDelivery) {
        this.modeOfDelivery = modeOfDelivery;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public int getUserID() {
        return userID;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    public int getCourseID() {
        return courseID;
    }

    public void setCourseID(int courseID) {
        this.courseID = courseID;
    }

    public String getStudentNo() {
        return studentNo;
    }

    public void setStudentNo(String studentNo) {
        this.studentNo = studentNo;
    }

    public String getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(String birthDate) {
        this.birthDate = birthDate;
    }

    public String getBirtPlace() {
        return birthPlace;
    }

    public void setBirtPlace(String birtPlace) {
        this.birthPlace = birtPlace;
    }

    public String getLastSemAttended() {
        return lastSemAttended;
    }

    public void setLastSemAttended(String lastSemAttended) {
        this.lastSemAttended = lastSemAttended;
    }

    public String getPresentHomeAdd() {
        return presentHomeAdd;
    }

    public void setPresentHomeAdd(String presentHomeAdd) {
        this.presentHomeAdd = presentHomeAdd;
    }

    public String getNameOfSchoolLastAttended() {
        return nameOfSchoolLastAttended;
    }

    public void setNameOfSchoolLastAttended(String nameOfSchoolLastAttended) {
        this.nameOfSchoolLastAttended = nameOfSchoolLastAttended;
    }

    public String getAddressOfSchoolLastAttended() {
        return addressOfSchoolLastAttended;
    }

    public void setAddressOfSchoolLastAttended(String addressOfSchoolLastAttended) {
        this.addressOfSchoolLastAttended = addressOfSchoolLastAttended;
    }

    public int getStudentStatusID() {
        return studentStatusID;
    }

    public void setStudentStatusID(int studentStatusID) {
        this.studentStatusID = studentStatusID;
    }

    public int getPurpose() {
        return purposeID;
    }

    public void setPurpose(int purposeID) {
        this.purposeID = purposeID;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public int getRequestStatusID() {
        return requestStatusID;
    }

    public void setRequestStatusID(int requestStatusID) {
        this.requestStatusID = requestStatusID;
    }

    public int getPurposeID() {
        return purposeID;
    }

    public void setPurposeID(int purposeID) {
        this.purposeID = purposeID;
    }

    public String getBirthPlace() {
        return birthPlace;
    }

    public void setBirthPlace(String birthPlace) {
        this.birthPlace = birthPlace;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getRequestStatus() {
        return requestStatus;
    }

    public void setRequestStatus(String requestStatus) {
        this.requestStatus = requestStatus;
    }

    public String getStudentStatus() {
        return studentStatus;
    }

    public void setStudentStatus(String studentStatus) {
        this.studentStatus = studentStatus;
    }

    public String getPurposeType() {
        return purposeType;
    }

    public void setPurposeType(String purposeType) {
        this.purposeType = purposeType;
    }

    public List<Document> getDocuments() {
        return documents;
    }

    public void setDocuments(List<Document> documents) {
        this.documents = documents;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getModeOfDeliveryType() {
        return modeOfDeliveryType;
    }

    public void setModeOfDeliveryType(String modeOfDeliveryType) {
        this.modeOfDeliveryType = modeOfDeliveryType;
    }

    public String getContactNo() {
        return contactNo;
    }

    public void setContactNo(String contactNo) {
        this.contactNo = contactNo;
    }
    
}
