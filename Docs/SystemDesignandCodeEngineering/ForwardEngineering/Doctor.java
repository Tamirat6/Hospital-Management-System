

/**
 * @author SOLOMON
 * @version 1.0
 * @created 04-Dec-2026 9:40:16 PM
 */
public class Doctor extends User {

	private Integer doctorId;
	private String licenseNumber;
	private String specialization;
	public MedicalRecord m_MedicalRecord;

	public Doctor(){

	}

	public void finalize() throws Throwable {
		super.finalize();
	}
	/**
	 * 
	 * @param patientId
	 */
	public String diagnose(Integer patientId){
		return "";
	}

	/**
	 * 
	 * @param patientId
	 */
	public void prescribeMedicine(Integer patientId){

	}

	/**
	 * 
	 * @param patientId
	 */
	public String viewPatientHistory(Integer patientId){
		return "";
	}
}//end Doctor