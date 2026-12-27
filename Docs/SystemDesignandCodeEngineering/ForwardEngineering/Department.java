

/**
 * @author SOLOMON
 * @version 1.0
 * @created 04-Dec-2026 9:44:26 PM
 */
public class Department {

	private Integer departmentId;
	private String departmentName;
	private String location;
	public Hospital m_Hospital;
	public Doctor m_Doctor;
	public Nurse m_Nurse;

	public Department(){

	}

	public void finalize() throws Throwable {

	}
	/**
	 * 
	 * @param staffId
	 */
	public void addStaff(Integer staffId){

	}

	/**
	 * 
	 * @param staffId
	 */
	public Boolean removeStaff(Integer staffId){
		return false;
	}

	public String viewStaff(){
		return "";
	}
}//end Department