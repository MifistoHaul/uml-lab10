public class AdministrativeEmployee extends Employee {

	public AdministrativeEmployee(int aSsNo, String aName, String aEmail) {
		super(aSsNo, aName, aEmail);
	}

	public String getPosition() {
		return "Administrative employee";
	}
}
