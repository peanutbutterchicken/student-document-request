
package main.controller;

import java.util.List;
import main.models.Document;

public class DocumentController {
    
    public int getDocumentTotalFee(List<Document> docs){
        int documentTotalFee = 0;
        
        for(Document doc : docs){
            documentTotalFee += doc.getPrice();
        }
        return documentTotalFee;
    }
}
