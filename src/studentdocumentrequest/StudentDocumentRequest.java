package studentdocumentrequest;

//testing frames
import main.view.auth.AuthMainFrame;

import com.formdev.flatlaf.FlatLightLaf;
import java.awt.Font;
import java.awt.FontFormatException;
import java.io.IOException;
import javax.swing.UIManager;
import main.view.accounting.AccountingMainFrame;
import main.view.student.StudentMainFrame;



public class StudentDocumentRequest {

    public static void main(String[] args) throws FontFormatException, IOException {
        FlatLightLaf.setup();

// title bar alis o hindi
//      mainFrame.dispose();
//      mainFrame.setUndecorated(true);

//       mainFrame.setLocationRelativeTo(null);
//       mainFrame.setVisible(true);
   

    // first frame to run
    AuthMainFrame authFrame = new AuthMainFrame();
    authFrame.setLocationRelativeTo(null);
    authFrame.setVisible(true);

    
    // testing frames per role
//    AccountingMainFrame frame = new AccountingMainFrame();
//    frame.setLocationRelativeTo(null);
//    frame.setVisible(true);
    
//    StudentMainFrame frame = new StudentMainFrame();
//    frame.setLocationRelativeTo(null);
//    frame.setVisible(true);
    }
}
