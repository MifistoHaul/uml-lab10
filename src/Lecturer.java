import java.util.Vector;

public class Lecturer extends ResearchAssociate {
	public Vector<Course> _teaches = new Vector<Course>();

	public Lecturer(int aSsNo, String aName, String aEmail, String aFieldOfStudy) {
		super(aSsNo, aName, aEmail, aFieldOfStudy);
	}

	public String getPosition() {
		return "Lecturer";
	}

	public void assignToCourse(Course aCourse) {
		if (!this._teaches.contains(aCourse)) {
			this._teaches.add(aCourse);
			aCourse._teaches.add(this);
		}
	}
}
