
package main.controller;

/**
 *
 * @author markj
 */
import DAO.SystemEmailCredentialDAO;
import java.io.File;
import java.util.Properties;

import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import main.models.User;

import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import javax.mail.Authenticator;
import javax.mail.Multipart;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMultipart;
import main.models.SystemEmailCredential;

public class EmailServiceController {
    
    public void sendEmail(String textMessage) {
        // Recipient's email
        String to = User.getCurrentUser().getEmail();

        // Sender's email using properties file. File is not inside the repo to hide credentials. Problem is when the source code is run on another machine, have to make proper alternative.
        String senderEmail, senderAppPassword;
        
        SystemEmailCredentialDAO dao = new SystemEmailCredentialDAO();
        SystemEmailCredential creds = dao.getSystemEmailCredential();
        
        if(creds == null){
            System.out.println("Error: System mailing credential" + " Provider Name: " + creds.getProviderName() + " Mail: " + creds.getEmail() + " App password: " + creds.getAppPassword());
            return;
        }
        senderEmail = creds.getEmail();
        senderAppPassword = creds.getAppPassword();


        if (senderEmail == null || senderAppPassword == null) {
            System.err.println("Sender email or password not set. Exiting.");
            return;
        }

        // Initiate Email Service to send a simple text message:
        String from = senderEmail;
        final String username = senderEmail;
        final String password = senderAppPassword;

        String host = "smtp.gmail.com"; // Host to change accordingly.

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", host);
        props.put("mail.smtp.port", "587"); // Value to change accordingly.

        // Get the Session object.
        Session session = Session.getInstance(props,
            new javax.mail.Authenticator() {
                protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });
        
        try {
            // Create a default MimeMessage object.
            Message message = new MimeMessage(session);
            // Set From: header field of the header.
            message.setFrom(new InternetAddress(from));
            // Set To: header field of the header.
            message.setRecipients(Message.RecipientType.TO,
                    InternetAddress.parse(to));
            // Set Subject: header field
            message.setSubject("Student Document Request System: Verification Code");
            
            // Now set the actual message
            message.setText(textMessage);

            // Send message
            Transport.send(message);

            System.out.println("Sent message successfully....");

      } catch (MessagingException e) {
         throw new RuntimeException(e);
      }
    }
    
    public static boolean isEmailValid(String email){
        boolean result = true;
        try{
            InternetAddress internetAddress = new InternetAddress(email);
            internetAddress.validate();
        }
        catch(AddressException e){
            result = false;
        }
        return result;
    }
    
    public void sendEmailWithAttachments(String to, String subject, String textMessage, List<File> attachments) {
        SystemEmailCredentialDAO dao = new SystemEmailCredentialDAO();
        SystemEmailCredential creds = dao.getSystemEmailCredential();

        if (creds == null || creds.getEmail() == null || creds.getAppPassword() == null) {
            System.err.println("Error: Missing email credentials in system_email_credential table.");
            return;
        }

        final String username = creds.getEmail();
        final String password = creds.getAppPassword();
        String host = "smtp.gmail.com";

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", host);
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props,
            new Authenticator() {
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(username, password);
                }
            }
        );

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(username));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
            message.setSubject(subject);

            // Create the message part
            MimeBodyPart messageBodyPart = new MimeBodyPart();
            messageBodyPart.setText(textMessage);

            Multipart multipart = new MimeMultipart();
            multipart.addBodyPart(messageBodyPart);

            // Add attachments if any
            if (attachments != null) {
                for (File file : attachments) {
                    if (file.exists() && file.isFile()) {
                        MimeBodyPart attachPart = new MimeBodyPart();
                        attachPart.attachFile(file);
                        multipart.addBodyPart(attachPart);
                    } else {
                        System.err.println("Attachment skipped (invalid file): " + file.getAbsolutePath());
                    }
                }
            }

            // Set the complete message parts
            message.setContent(multipart);

            // Send message
            Transport.send(message);

            System.out.println("✅ Email sent successfully with attachments.");

        } catch (MessagingException | java.io.IOException e) {
            e.printStackTrace();
        }
    }
}
