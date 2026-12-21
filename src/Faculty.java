import java.util.Vector;

public class Faculty {
	public String _name;
	public University _university;
	public Vector<Institute> _institutes = new Vector<Institute>();
	public Employee _dean;

	public Faculty(String aName) {
		this._name = aName;
	}

	public void addInstitute(Institute aInstitute) {
		if (!this._institutes.contains(aInstitute)) {
			this._institutes.add(aInstitute);
			aInstitute._faculty = this;
		}
	}

	public void setDean(Employee aDean) {
		if (this._dean != null) {
			this._dean._leads = null;
		}
		if (aDean._leads != null && aDean._leads != this) {
			aDean._leads._dean = null;
		}
		this._dean = aDean;
		aDean._leads = this;
	}

	public Employee getDean() {
		return this._dean;
	}
}
