

/**
 * @author SOLOMON
 * @version 1.0
 * @created 04-Dec-2026 9:44:41 PM
 */
public class Payment {

	private double amount;
	private Date paymentDate;
	private Integer paymentId;
	private String paymentStatus;
	public Patient m_Patient;

	public Payment(){

	}

	public void finalize() throws Throwable {

	}
	public String checkPaymentStatus(){
		return "";
	}

	public String generateReceipt(){
		return "";
	}

	/**
	 * 
	 * @param amount
	 */
	public Boolean makePayment(double amount){
		return false;
	}
}//end Payment