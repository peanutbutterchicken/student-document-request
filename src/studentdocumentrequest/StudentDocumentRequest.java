package studentdocumentrequest;

//testing frames
import main.view.auth.MainFrame;

import com.formdev.flatlaf.FlatLightLaf;



public class StudentDocumentRequest {

    public static void main(String[] args) {
        FlatLightLaf.setup();

// title bar alis o hindi
//      mainFrame.dispose();
//      mainFrame.setUndecorated(true);

//       mainFrame.setLocationRelativeTo(null);
//       mainFrame.setVisible(true);
   

    // testing frames
    MainFrame authFrame = new MainFrame();
    authFrame.setLocationRelativeTo(null);
    authFrame.setVisible(true);

    }
    
}
