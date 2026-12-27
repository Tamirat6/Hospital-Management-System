

/**
 * @author SOLOMON
 * @version 1.0
 * @created 04-Dec-2026 9:43:11 PM
 */
public class Admin extends User {

	private Integer adminId;
	private String role;

	public Admin(){

	}

	public void finalize() throws Throwable {
		super.finalize();
	}
	/**
	 * 
	 * @param username
	 */
	public void addUser(String username){

	}

	/**
	 * 
	 * @param userId
	 */
	public Boolean removeUser(Integer userId){
		return false;
	}

	public String viewReports(){
		return "";
	}
}//end Admin