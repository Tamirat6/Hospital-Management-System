

/**
 * @author SOLOMON
 * @version 1.0
 * @created 04-Dec-2026 9:46:06 PM
 */
public class Medicine {

	private Integer medicineId;
	private String medicineName;
	private double price;
	private Integer quantity;
	public Prescription m_Prescription;

	public Medicine(){

	}

	public void finalize() throws Throwable {

	}
	public Boolean checkAvailability(){
		return false;
	}

	public double getPrice(){
		return 0;
	}

	/**
	 * 
	 * @param quantity
	 */
	public void updateQuantity(Integer quantity){

	}
}//end Medicine