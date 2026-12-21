import java.util.Date;
import java.util.Vector;

public class Project {
	public String _name;
	public Date _start;
	public Date _end;
	public Vector<Participation> _participations = new Vector<Participation>();

	public Project(String aName, Date aStart, Date aEnd) {
		this._name = aName;
		this._start = aStart;
		this._end = aEnd;
	}

	public int getTotalHours() {
		int total = 0;
		for (Participation participation : this._participations) {
			total += participation._hours;
		}
		return total;
	}
}
