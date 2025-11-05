
package main.view.admin.cards;

import DAO.SystemEmailCredentialDAO;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import java.awt.BorderLayout;
import java.awt.Color;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.swing.BoxLayout;
import javax.swing.JScrollPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import main.models.Document;
import main.models.Payment;
import main.models.Request;
import main.models.SystemEmailCredential;
import main.models.User;

import main.view.resources.components.FileCard;

public class StaffEmailProcessRequestPanel extends javax.swing.JPanel {

    List<Document> selectedDocs;
    List<File> fileList;
    FileCard fileCard;
    
    public StaffEmailProcessRequestPanel(Request req, User requester, List<Document> docs, Payment payment) {
        initComponents();
        loadRequestDetails(req, docs);
        loadRequesterDetails(requester);
        loadPaymentDetails(payment);
        loadEmailDetails(requester);
        initFilePanelScroll();
        
        initDesign();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        label1 = new java.awt.Label();
        datePicker = new raven.datetime.component.date.DatePicker();
        jFileChooser = new javax.swing.JFileChooser();
        jPanel2 = new javax.swing.JPanel();
        pnlRequester = new javax.swing.JPanel();
        lblFName = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        lblLName = new javax.swing.JLabel();
        lblMName = new javax.swing.JLabel();
        lblBPlace = new javax.swing.JLabel();
        lblCourse = new javax.swing.JLabel();
        lblStudentNo = new javax.swing.JLabel();
        lblPresentHomeAdd = new javax.swing.JLabel();
        lblNameOfSchoolLast = new javax.swing.JLabel();
        lblEmail = new javax.swing.JLabel();
        lblAddOfSchoolLast = new javax.swing.JLabel();
        lblBDate = new javax.swing.JLabel();
        lblStudentStatus = new javax.swing.JLabel();
        lblContactNo = new javax.swing.JLabel();
        lblLastSem = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        jLabel34 = new javax.swing.JLabel();
        jLabel35 = new javax.swing.JLabel();
        jLabel36 = new javax.swing.JLabel();
        jLabel57 = new javax.swing.JLabel();
        jLabel40 = new javax.swing.JLabel();
        pnlRequester1 = new javax.swing.JPanel();
        lblReferenceNo = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel13 = new javax.swing.JLabel();
        lblAmount = new javax.swing.JLabel();
        lblPaymentDate = new javax.swing.JLabel();
        pnlRequester2 = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        jSeparator3 = new javax.swing.JSeparator();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jTextField15 = new javax.swing.JTextField();
        jComboBox6 = new javax.swing.JComboBox<>();
        jComboBox7 = new javax.swing.JComboBox<>();
        jLabel38 = new javax.swing.JLabel();
        jLabel39 = new javax.swing.JLabel();
        jLabel50 = new javax.swing.JLabel();
        jLabel55 = new javax.swing.JLabel();
        lblPaymentID = new javax.swing.JLabel();
        pnlRequester3 = new javax.swing.JPanel();
        lblPurpose = new javax.swing.JLabel();
        jSeparator4 = new javax.swing.JSeparator();
        jLabel41 = new javax.swing.JLabel();
        jLabel42 = new javax.swing.JLabel();
        lblMode = new javax.swing.JLabel();
        pnlRequester4 = new javax.swing.JPanel();
        jLabel44 = new javax.swing.JLabel();
        jSeparator5 = new javax.swing.JSeparator();
        jLabel45 = new javax.swing.JLabel();
        jLabel46 = new javax.swing.JLabel();
        jLabel47 = new javax.swing.JLabel();
        jTextField16 = new javax.swing.JTextField();
        jComboBox8 = new javax.swing.JComboBox<>();
        jComboBox9 = new javax.swing.JComboBox<>();
        lblRequestID = new javax.swing.JLabel();
        btnViewDocs = new javax.swing.JButton();
        lblRequestStatus = new javax.swing.JLabel();
        jLabel51 = new javax.swing.JLabel();
        jLabel52 = new javax.swing.JLabel();
        jLabel53 = new javax.swing.JLabel();
        jLabel54 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        pnlUploadFile = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel59 = new javax.swing.JLabel();
        lblUploadIcon = new javax.swing.JLabel();
        jSeparator6 = new javax.swing.JSeparator();
        jLabel58 = new javax.swing.JLabel();
        jLabel37 = new javax.swing.JLabel();
        lblEmailRecipient = new javax.swing.JLabel();
        jLabel48 = new javax.swing.JLabel();
        lblEmailSender = new javax.swing.JLabel();
        pnlFilePanelContainer = new javax.swing.JPanel();
        pnlFileList = new javax.swing.JPanel();

        label1.setText("label1");

        setBackground(new java.awt.Color(255, 255, 255));
        setPreferredSize(new java.awt.Dimension(750, 500));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlRequester.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        pnlRequester.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblFName.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblFName.setForeground(new java.awt.Color(0, 102, 204));
        lblFName.setText("First name");
        pnlRequester.add(lblFName, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 50, 180, -1));

        jSeparator1.setForeground(new java.awt.Color(0, 0, 0));
        pnlRequester.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 690, -1));

        lblLName.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblLName.setForeground(new java.awt.Color(0, 102, 204));
        lblLName.setText("Last name");
        pnlRequester.add(lblLName, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 80, 200, -1));

        lblMName.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblMName.setForeground(new java.awt.Color(0, 102, 204));
        lblMName.setText("Middle name");
        pnlRequester.add(lblMName, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 110, 200, -1));

        lblBPlace.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblBPlace.setForeground(new java.awt.Color(0, 102, 204));
        lblBPlace.setText("Birth place");
        pnlRequester.add(lblBPlace, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 140, 190, -1));

        lblCourse.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblCourse.setForeground(new java.awt.Color(0, 102, 204));
        lblCourse.setText("Course");
        pnlRequester.add(lblCourse, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 200, 190, -1));

        lblStudentNo.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblStudentNo.setForeground(new java.awt.Color(0, 102, 204));
        lblStudentNo.setText("Student no.");
        pnlRequester.add(lblStudentNo, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 230, 190, -1));

        lblPresentHomeAdd.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblPresentHomeAdd.setForeground(new java.awt.Color(0, 102, 204));
        lblPresentHomeAdd.setText("Present Home Address");
        pnlRequester.add(lblPresentHomeAdd, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 50, 200, 20));

        lblNameOfSchoolLast.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblNameOfSchoolLast.setForeground(new java.awt.Color(0, 102, 204));
        lblNameOfSchoolLast.setText("Name of Sch. Last Atteneded");
        pnlRequester.add(lblNameOfSchoolLast, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 110, 200, -1));

        lblEmail.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblEmail.setForeground(new java.awt.Color(0, 102, 204));
        lblEmail.setText("Email");
        pnlRequester.add(lblEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 200, 200, 20));

        lblAddOfSchoolLast.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblAddOfSchoolLast.setForeground(new java.awt.Color(0, 102, 204));
        lblAddOfSchoolLast.setText("Address of Sch. Last Attended");
        pnlRequester.add(lblAddOfSchoolLast, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 140, 200, 20));

        lblBDate.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblBDate.setForeground(new java.awt.Color(0, 102, 204));
        lblBDate.setText("Birth date");
        pnlRequester.add(lblBDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 170, 190, -1));

        lblStudentStatus.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblStudentStatus.setForeground(new java.awt.Color(0, 102, 204));
        lblStudentStatus.setText("Student Status");
        pnlRequester.add(lblStudentStatus, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 170, 200, 20));

        lblContactNo.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblContactNo.setForeground(new java.awt.Color(0, 102, 204));
        lblContactNo.setText("Contact No.");
        pnlRequester.add(lblContactNo, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 230, 200, 20));

        lblLastSem.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblLastSem.setForeground(new java.awt.Color(0, 102, 204));
        lblLastSem.setText("Last Sem/ Yr. Attended");
        pnlRequester.add(lblLastSem, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 80, 200, -1));

        jLabel24.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel24.setText("First name:");
        pnlRequester.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 50, -1, -1));

        jLabel25.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel25.setText("Last name:");
        pnlRequester.add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 80, -1, -1));

        jLabel26.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel26.setText("Middle name:");
        pnlRequester.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 110, -1, -1));

        jLabel27.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel27.setText("Birth place:");
        pnlRequester.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 140, -1, -1));

        jLabel28.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel28.setText("Birth date:");
        pnlRequester.add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 170, -1, -1));

        jLabel29.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel29.setText("Course:");
        pnlRequester.add(jLabel29, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 200, -1, -1));

        jLabel30.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel30.setText("Student no:");
        pnlRequester.add(jLabel30, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 230, 70, -1));

        jLabel31.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel31.setText("Present Home Address:");
        pnlRequester.add(jLabel31, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 50, -1, 20));

        jLabel32.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel32.setText("Last Sem/ Yr. Attended:");
        pnlRequester.add(jLabel32, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 80, -1, -1));

        jLabel33.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel33.setText("Name of Sch. Last Atteneded:");
        pnlRequester.add(jLabel33, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 110, -1, -1));

        jLabel34.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel34.setText("Address of Sch. Last Attended:");
        pnlRequester.add(jLabel34, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 140, 170, 20));

        jLabel35.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel35.setText("Student Status:");
        pnlRequester.add(jLabel35, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 170, 80, 20));

        jLabel36.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel36.setText("Email:");
        pnlRequester.add(jLabel36, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 200, 40, 20));

        jLabel57.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel57.setText("Requester Details");
        pnlRequester.add(jLabel57, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        jLabel40.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel40.setText("Contact No:");
        pnlRequester.add(jLabel40, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 230, 70, 20));

        jPanel2.add(pnlRequester, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 710, -1));

        pnlRequester1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        pnlRequester1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblReferenceNo.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblReferenceNo.setForeground(new java.awt.Color(0, 102, 204));
        lblReferenceNo.setText("Reference Number");
        pnlRequester1.add(lblReferenceNo, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 40, 260, -1));

        jSeparator2.setForeground(new java.awt.Color(0, 0, 0));
        pnlRequester1.add(jSeparator2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 690, -1));

        jLabel13.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel13.setText("Payment Details");
        pnlRequester1.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        lblAmount.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblAmount.setForeground(new java.awt.Color(0, 102, 204));
        lblAmount.setText("Amount");
        pnlRequester1.add(lblAmount, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 60, 150, 20));

        lblPaymentDate.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblPaymentDate.setForeground(new java.awt.Color(0, 102, 204));
        lblPaymentDate.setText("Payment Date");
        pnlRequester1.add(lblPaymentDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 40, 160, -1));

        pnlRequester2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        pnlRequester2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel15.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel15.setText("Purpose");
        pnlRequester2.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 50, -1, -1));

        jSeparator3.setForeground(new java.awt.Color(0, 0, 0));
        pnlRequester2.add(jSeparator3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 690, -1));

        jLabel16.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel16.setText("Request Details");
        pnlRequester2.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        jLabel17.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel17.setText("Document");
        pnlRequester2.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 80, -1, -1));

        jLabel20.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel20.setText("Mode");
        pnlRequester2.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 50, -1, -1));
        pnlRequester2.add(jTextField15, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 48, 200, 20));

        jComboBox6.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        pnlRequester2.add(jComboBox6, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 80, 200, -1));

        jComboBox7.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        pnlRequester2.add(jComboBox7, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 50, 200, -1));

        pnlRequester1.add(pnlRequester2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 270, 710, 240));

        jLabel38.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel38.setText("Reference Number:");
        pnlRequester1.add(jLabel38, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 40, -1, -1));

        jLabel39.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel39.setText("Payment Date:");
        pnlRequester1.add(jLabel39, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 40, -1, -1));

        jLabel50.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel50.setText("Amount:");
        pnlRequester1.add(jLabel50, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 60, -1, 20));

        jLabel55.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel55.setText("Payment ID:");
        pnlRequester1.add(jLabel55, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 10, -1, -1));

        lblPaymentID.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblPaymentID.setForeground(new java.awt.Color(0, 102, 204));
        lblPaymentID.setText("0000");
        pnlRequester1.add(lblPaymentID, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 10, -1, -1));

        jPanel2.add(pnlRequester1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 360, 710, 90));

        pnlRequester3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        pnlRequester3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblPurpose.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblPurpose.setForeground(new java.awt.Color(0, 102, 204));
        lblPurpose.setText("Purpose");
        pnlRequester3.add(lblPurpose, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 40, 240, -1));

        jSeparator4.setForeground(new java.awt.Color(0, 0, 0));
        pnlRequester3.add(jSeparator4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 690, -1));

        jLabel41.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel41.setText("Request Details");
        pnlRequester3.add(jLabel41, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        jLabel42.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel42.setText("Document:");
        pnlRequester3.add(jLabel42, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 60, -1, 20));

        lblMode.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblMode.setForeground(new java.awt.Color(0, 102, 204));
        lblMode.setText("Mode");
        pnlRequester3.add(lblMode, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 40, 210, -1));

        pnlRequester4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        pnlRequester4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel44.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel44.setText("Purpose");
        pnlRequester4.add(jLabel44, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 50, -1, -1));

        jSeparator5.setForeground(new java.awt.Color(0, 0, 0));
        pnlRequester4.add(jSeparator5, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 690, -1));

        jLabel45.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel45.setText("Request Details");
        pnlRequester4.add(jLabel45, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        jLabel46.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel46.setText("Document");
        pnlRequester4.add(jLabel46, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 80, -1, -1));

        jLabel47.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel47.setText("Mode");
        pnlRequester4.add(jLabel47, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 50, -1, -1));
        pnlRequester4.add(jTextField16, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 48, 200, 20));

        jComboBox8.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        pnlRequester4.add(jComboBox8, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 80, 200, -1));

        jComboBox9.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        pnlRequester4.add(jComboBox9, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 50, 200, -1));

        pnlRequester3.add(pnlRequester4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 270, 710, 240));

        lblRequestID.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblRequestID.setForeground(new java.awt.Color(0, 102, 204));
        lblRequestID.setText("0000");
        pnlRequester3.add(lblRequestID, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 10, -1, -1));

        btnViewDocs.setText("View Documents ...");
        btnViewDocs.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnViewDocsActionPerformed(evt);
            }
        });
        pnlRequester3.add(btnViewDocs, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 60, -1, -1));

        lblRequestStatus.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblRequestStatus.setForeground(new java.awt.Color(0, 102, 204));
        lblRequestStatus.setText("Request Status");
        pnlRequester3.add(lblRequestStatus, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 60, 150, -1));

        jLabel51.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel51.setText("Mode:");
        pnlRequester3.add(jLabel51, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 40, -1, -1));

        jLabel52.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel52.setText("Request Status:");
        pnlRequester3.add(jLabel52, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 60, -1, -1));

        jLabel53.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel53.setText("Purpose:");
        pnlRequester3.add(jLabel53, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 40, -1, -1));

        jLabel54.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel54.setText("Request ID:");
        pnlRequester3.add(jLabel54, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 10, -1, -1));

        jPanel2.add(pnlRequester3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 260, 710, 90));

        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlUploadFile.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 153, 51)));
        pnlUploadFile.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                pnlUploadFileMouseClicked(evt);
            }
        });
        pnlUploadFile.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                pnlUploadFileKeyPressed(evt);
            }
        });
        pnlUploadFile.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Roboto", 1, 10)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 153, 51));
        jLabel2.setText("Max file size: 00MB");
        pnlUploadFile.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 60, -1, -1));

        jLabel59.setFont(new java.awt.Font("Roboto", 1, 12)); // NOI18N
        jLabel59.setText("Click to Upload File");
        pnlUploadFile.add(jLabel59, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 40, -1, 20));

        lblUploadIcon.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        pnlUploadFile.add(lblUploadIcon, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 10, 30, 30));

        jPanel1.add(pnlUploadFile, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 40, 150, 100));

        jSeparator6.setForeground(new java.awt.Color(0, 0, 0));
        jPanel1.add(jSeparator6, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 210, 20));

        jLabel58.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jLabel58.setText("Upload and Attach File");
        jPanel1.add(jLabel58, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, -1, -1));

        jLabel37.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel37.setText("To:");
        jPanel1.add(jLabel37, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 410, 30, 20));

        lblEmailRecipient.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblEmailRecipient.setForeground(new java.awt.Color(0, 153, 51));
        lblEmailRecipient.setText("sample@gmail.com");
        jPanel1.add(lblEmailRecipient, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 410, 180, 20));

        jLabel48.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        jLabel48.setText("From:");
        jPanel1.add(jLabel48, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 390, 40, 20));

        lblEmailSender.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        lblEmailSender.setForeground(new java.awt.Color(0, 153, 51));
        lblEmailSender.setText("sample@gmail.com");
        jPanel1.add(lblEmailSender, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 390, 180, 20));

        pnlFilePanelContainer.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        pnlFilePanelContainer.setLayout(new java.awt.BorderLayout());

        pnlFileList.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        pnlFileList.setToolTipText("");
        pnlFileList.setLayout(new javax.swing.BoxLayout(pnlFileList, javax.swing.BoxLayout.LINE_AXIS));
        pnlFilePanelContainer.add(pnlFileList, java.awt.BorderLayout.CENTER);

        jPanel1.add(pnlFilePanelContainer, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 150, 210, 220));

        jPanel2.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 0, 230, 450));

        add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 990, 480));
    }// </editor-fold>//GEN-END:initComponents

    private void btnViewDocsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnViewDocsActionPerformed
        if (selectedDocs == null || selectedDocs.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this,
                "No documents selected.",
                "PDM-SDRS",
                javax.swing.JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        StringBuilder sb = new StringBuilder("<html><body style='width:250px;'>");
        sb.append("<b>Documents Requested:</b><br><br>");
        for (Document doc : selectedDocs) {
            sb.append("• ").append(doc.getName()).append("<br>");
        }
        sb.append("</body></html>");

        javax.swing.JOptionPane.showMessageDialog(this,
        sb.toString(),
        "PDM-SDRS",
        javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btnViewDocsActionPerformed

    private void pnlUploadFileKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_pnlUploadFileKeyPressed
        
    }//GEN-LAST:event_pnlUploadFileKeyPressed

    private void pnlUploadFileMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlUploadFileMouseClicked
        initFileChooser();
    }//GEN-LAST:event_pnlUploadFileMouseClicked
    
    private void loadRequestDetails(Request req, List<Document> docs){
        lblRequestID.setText(String.valueOf(req.getID()));
        lblBPlace.setText(req.getBirthPlace());
        lblBDate.setText(req.getBirthDate());
        lblCourse.setText(req.getCourseName());
        lblStudentNo.setText(req.getStudentNo());
        lblPresentHomeAdd.setText(req.getPresentHomeAdd());
        lblLastSem.setText(req.getLastSemAttended());
        lblNameOfSchoolLast.setText(req.getNameOfSchoolLastAttended());
        lblAddOfSchoolLast.setText(req.getAddressOfSchoolLastAttended());
        lblStudentStatus.setText(req.getStudentStatus());
        lblContactNo.setText(req.getContactNo());
        lblPurpose.setText(req.getPurposeType());
        lblMode.setText(req.getModeOfDeliveryType());
        lblRequestStatus.setText(req.getRequestStatus());
    }
    
    private void loadRequesterDetails(User requester){
        lblFName.setText(requester.getFirstname());
        lblMName.setText(requester.getMiddlename());
        lblLName.setText(requester.getLastname());
        lblEmail.setText(requester.getEmail());
    }
    
    private void loadPaymentDetails(Payment payment){
        lblPaymentID.setText(String.valueOf(payment.getId()));
        lblReferenceNo.setText(payment.getReferenceNo());
        lblAmount.setText(String.valueOf(payment.getAmount()));
        lblPaymentDate.setText(payment.getDatePaid());
    }
    
    private void loadEmailDetails(User requester){
        SystemEmailCredentialDAO dao = new SystemEmailCredentialDAO();
        SystemEmailCredential cred = dao.getSystemEmailCredential();
        lblEmailRecipient.setText(requester.getEmail());
        lblEmailSender.setText(cred.getEmail());
    }
    
    public void setTxtDocRequested(List<Document> docs){
        this.selectedDocs = docs;

        if (docs == null || docs.isEmpty()) {
            btnViewDocs.setEnabled(false);
            btnViewDocs.setText("No Documents");
        } else {
            btnViewDocs.setEnabled(true);
            btnViewDocs.setText("View Documents (" + docs.size() + ")");
        }
    }
    
    public void initFileChooser(){
        pnlFileList.setLayout(new BoxLayout(pnlFileList, BoxLayout.Y_AXIS));
        jFileChooser.setMultiSelectionEnabled(true);
        jFileChooser.setFileSelectionMode(jFileChooser.FILES_ONLY);
        FileNameExtensionFilter fileFilter = new FileNameExtensionFilter("Documents (*.docx & *.pdf)", ".docx", ".pdf");
        jFileChooser.addChoosableFileFilter(fileFilter);
        
        int result = jFileChooser.showOpenDialog(this);
        
        if(result == jFileChooser.APPROVE_OPTION){
            File[] selectedFiles = jFileChooser.getSelectedFiles();
            fileList = new ArrayList<>(Arrays.asList(selectedFiles));
            
            for(File file : fileList){
                System.out.println(file.getAbsolutePath());
                pnlFileList.add(new FileCard(file, pnlFileList, fileList));
                pnlFileList.getBounds();
                pnlFileList.repaint();
                pnlFileList.revalidate();
            }
        }
    }
    
    public List<File> getSelectedFileList(){
        return fileList;
    }
    
    public void initFilePanelScroll(){
        JScrollPane scrollPane = new JScrollPane(pnlFileList);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        pnlFilePanelContainer.add(scrollPane, BorderLayout.CENTER);
    }
    
    private void initDesign(){
        FlatSVGIcon uploadIcon = new FlatSVGIcon("main/view/resources/icons/upload_file.svg");
        uploadIcon.setColorFilter(new FlatSVGIcon.ColorFilter(c -> new Color(0,153,51)));
        lblUploadIcon.setIcon(uploadIcon);
    }
        
        
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnViewDocs;
    private raven.datetime.component.date.DatePicker datePicker;
    private javax.swing.JComboBox<String> jComboBox6;
    private javax.swing.JComboBox<String> jComboBox7;
    private javax.swing.JComboBox<String> jComboBox8;
    private javax.swing.JComboBox<String> jComboBox9;
    private javax.swing.JFileChooser jFileChooser;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel44;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel46;
    private javax.swing.JLabel jLabel47;
    private javax.swing.JLabel jLabel48;
    private javax.swing.JLabel jLabel50;
    private javax.swing.JLabel jLabel51;
    private javax.swing.JLabel jLabel52;
    private javax.swing.JLabel jLabel53;
    private javax.swing.JLabel jLabel54;
    private javax.swing.JLabel jLabel55;
    private javax.swing.JLabel jLabel57;
    private javax.swing.JLabel jLabel58;
    private javax.swing.JLabel jLabel59;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JSeparator jSeparator5;
    private javax.swing.JSeparator jSeparator6;
    private javax.swing.JTextField jTextField15;
    private javax.swing.JTextField jTextField16;
    private java.awt.Label label1;
    private javax.swing.JLabel lblAddOfSchoolLast;
    private javax.swing.JLabel lblAmount;
    private javax.swing.JLabel lblBDate;
    private javax.swing.JLabel lblBPlace;
    private javax.swing.JLabel lblContactNo;
    private javax.swing.JLabel lblCourse;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblEmailRecipient;
    private javax.swing.JLabel lblEmailSender;
    private javax.swing.JLabel lblFName;
    private javax.swing.JLabel lblLName;
    private javax.swing.JLabel lblLastSem;
    private javax.swing.JLabel lblMName;
    private javax.swing.JLabel lblMode;
    private javax.swing.JLabel lblNameOfSchoolLast;
    private javax.swing.JLabel lblPaymentDate;
    private javax.swing.JLabel lblPaymentID;
    private javax.swing.JLabel lblPresentHomeAdd;
    private javax.swing.JLabel lblPurpose;
    private javax.swing.JLabel lblReferenceNo;
    private javax.swing.JLabel lblRequestID;
    private javax.swing.JLabel lblRequestStatus;
    private javax.swing.JLabel lblStudentNo;
    private javax.swing.JLabel lblStudentStatus;
    private javax.swing.JLabel lblUploadIcon;
    private javax.swing.JPanel pnlFileList;
    private javax.swing.JPanel pnlFilePanelContainer;
    private javax.swing.JPanel pnlRequester;
    private javax.swing.JPanel pnlRequester1;
    private javax.swing.JPanel pnlRequester2;
    private javax.swing.JPanel pnlRequester3;
    private javax.swing.JPanel pnlRequester4;
    private javax.swing.JPanel pnlUploadFile;
    // End of variables declaration//GEN-END:variables
}
