import java.util.Vector;

public class Institute {
	public String _name;
	public String _address;
	public Faculty _faculty;
	public Vector<ResearchAssociate> _researchers = new Vector<ResearchAssociate>();

	public Institute(String aName, String aAddress) {
		this._name = aName;
		this._address = aAddress;
	}

	public void addResearcher(ResearchAssociate aResearcher) {
		if (!this._researchers.contains(aResearcher)) {
			this._researchers.add(aResearcher);
			aResearcher._institutes.add(this);
		}
	}
}
