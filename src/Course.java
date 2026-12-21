import java.util.Vector;

public class Course {
	public String _name;
	public int _id;
	public float _hours;
	public Vector<Lecturer> _teaches = new Vector<Lecturer>();

	public Course(String aName, int aId, float aHours) {
		this._name = aName;
		this._id = aId;
		this._hours = aHours;
	}

	public String getInfo() {
		return "Course #" + this._id + " \"" + this._name + "\", " + this._hours + " h/week";
	}
}
