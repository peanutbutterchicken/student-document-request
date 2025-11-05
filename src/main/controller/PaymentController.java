
package main.controller;

import DAO.PaymentDAO;
import DAO.RequestDAO;
import main.models.Payment;

public class PaymentController {
    PaymentDAO paymentDAO;
    RequestDAO requestDAO;
    
    public void createPayment(Payment payment, int requestId){
        paymentDAO = new PaymentDAO();
        requestDAO = new RequestDAO();
        paymentDAO.addNewPaymentByRequestId(payment, requestId);
        requestDAO.updateRequestStatus(2, requestId); // 2 = PAYMENT_SUBMITTED
    }
}
