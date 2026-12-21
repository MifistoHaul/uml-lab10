import java.util.Vector;

public class ResearchAssociate extends Employee {
	public String _fieldOfStudy;
	public Vector<Institute> _institutes = new Vector<Institute>();
	public Vector<Participation> _participations = new Vector<Participation>();

	public ResearchAssociate(int aSsNo, String aName, String aEmail, String aFieldOfStudy) {
		super(aSsNo, aName, aEmail);
		this._fieldOfStudy = aFieldOfStudy;
	}

	public String getPosition() {
		return "Research associate";
	}

	public Participation joinProject(Project aProject, int aHours) {
		Participation participation = new Participation(aHours);
		participation._researchAssociate = this;
		participation._project = aProject;
		this._participations.add(participation);
		aProject._participations.add(participation);
		return participation;
	}
}
