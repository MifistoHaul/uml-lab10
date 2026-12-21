public abstract class Employee {
	public int _ssNo;
	public String _name;
	public String _email;
	public static int _counter;
	public Faculty _leads;

	public Employee(int aSsNo, String aName, String aEmail) {
		this._ssNo = aSsNo;
		this._name = aName;
		this._email = aEmail;
		_counter++;
	}

	public String getName() {
		return this._name;
	}

	public abstract String getPosition();

	public static int getCounter() {
		return _counter;
	}
}
