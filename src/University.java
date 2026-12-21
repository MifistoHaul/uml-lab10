import java.util.Vector;

public class University {
	public String _name;
	public Vector<Faculty> _faculties = new Vector<Faculty>();

	public University(String aName) {
		this._name = aName;
	}

	public void addFaculty(Faculty aFaculty) {
		if (!this._faculties.contains(aFaculty)) {
			this._faculties.add(aFaculty);
			aFaculty._university = this;
		}
	}
}
