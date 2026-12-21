import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
	static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");
	static final Scanner IN = new Scanner(System.in);

	static University university = new University("Voronezh State University");
	static List<Employee> employees = new ArrayList<Employee>();
	static List<Project> projects = new ArrayList<Project>();
	static List<Course> courses = new ArrayList<Course>();

	public static void main(String[] args) {
		System.out.println("=== University information system ===");
		try {
			boolean running = true;
			while (running) {
				printMenu();
				int choice = readInt("Choose action: ");
				switch (choice) {
				case 1: addFaculty(); break;
				case 2: addInstitute(); break;
				case 3: registerEmployee(); break;
				case 4: appointDean(); break;
				case 5: attachResearcher(); break;
				case 6: createProject(); break;
				case 7: joinProject(); break;
				case 8: createCourse(); break;
				case 9: assignLecturer(); break;
				case 10: showStructure(); break;
				case 11: loadDemoData(); break;
				case 0: running = false; break;
				default: System.out.println("Unknown action");
				}
			}
		} catch (NoSuchElementException e) {
			System.out.println("Input ended.");
		}
		System.out.println("Bye.");
	}

	static void printMenu() {
		System.out.println();
		System.out.println("1  Create faculty");
		System.out.println("2  Add institute to faculty");
		System.out.println("3  Register employee");
		System.out.println("4  Appoint dean");
		System.out.println("5  Attach researcher to institute");
		System.out.println("6  Create project");
		System.out.println("7  Join researcher to project");
		System.out.println("8  Create course");
		System.out.println("9  Assign lecturer to course");
		System.out.println("10 Show university structure");
		System.out.println("11 Load demo data");
		System.out.println("0  Exit");
	}

	// ---------- input helpers ----------

	static String readLine(String prompt) {
		System.out.print(prompt);
		return IN.nextLine().trim();
	}

	static int readInt(String prompt) {
		while (true) {
			String line = readLine(prompt);
			try {
				return Integer.parseInt(line);
			} catch (NumberFormatException e) {
				System.out.println("Please enter an integer");
			}
		}
	}

	static Date readDate(String prompt) {
		while (true) {
			String line = readLine(prompt + " (yyyy-MM-dd): ");
			try {
				return DATE_FORMAT.parse(line);
			} catch (ParseException e) {
				System.out.println("Wrong date format");
			}
		}
	}

	static int pick(String title, List<String> labels) {
		if (labels.isEmpty()) {
			System.out.println("Nothing to choose from: " + title);
			return -1;
		}
		System.out.println(title);
		for (int i = 0; i < labels.size(); i++) {
			System.out.println("  " + (i + 1) + ") " + labels.get(i));
		}
		int n = readInt("Number: ");
		if (n < 1 || n > labels.size()) {
			System.out.println("Invalid choice");
			return -1;
		}
		return n - 1;
	}

	static Faculty pickFaculty() {
		List<String> labels = new ArrayList<String>();
		for (Faculty f : university._faculties) {
			labels.add(f._name);
		}
		int i = pick("Faculties:", labels);
		return i < 0 ? null : university._faculties.get(i);
	}

	static Institute pickInstitute() {
		List<Institute> all = new ArrayList<Institute>();
		List<String> labels = new ArrayList<String>();
		for (Faculty f : university._faculties) {
			for (Institute inst : f._institutes) {
				all.add(inst);
				labels.add(inst._name + " (" + f._name + ")");
			}
		}
		int i = pick("Institutes:", labels);
		return i < 0 ? null : all.get(i);
	}

	static Employee pickEmployee(String title, Class<?> type) {
		List<Employee> candidates = new ArrayList<Employee>();
		List<String> labels = new ArrayList<String>();
		for (Employee e : employees) {
			if (type.isInstance(e)) {
				candidates.add(e);
				labels.add(e.getName() + ", " + e.getPosition());
			}
		}
		int i = pick(title, labels);
		return i < 0 ? null : candidates.get(i);
	}

	// ---------- use cases ----------

	static void addFaculty() {
		String name = readLine("Faculty name: ");
		university.addFaculty(new Faculty(name));
		System.out.println("Faculty created.");
	}

	static void addInstitute() {
		Faculty faculty = pickFaculty();
		if (faculty == null) return;
		String name = readLine("Institute name: ");
		String address = readLine("Institute address: ");
		faculty.addInstitute(new Institute(name, address));
		System.out.println("Institute added.");
	}

	static void registerEmployee() {
		System.out.println("Type: 1) administrative  2) research associate  3) lecturer");
		int type = readInt("Type: ");
		if (type < 1 || type > 3) {
			System.out.println("Invalid type");
			return;
		}
		int ssNo = readInt("Social security number: ");
		String name = readLine("Name: ");
		String email = readLine("E-mail: ");
		Employee employee;
		if (type == 1) {
			employee = new AdministrativeEmployee(ssNo, name, email);
		} else {
			String field = readLine("Field of study: ");
			employee = (type == 2)
					? new ResearchAssociate(ssNo, name, email, field)
					: new Lecturer(ssNo, name, email, field);
		}
		employees.add(employee);
		System.out.println("Registered: " + employee.getName() + " (" + employee.getPosition()
				+ "). Employees total: " + Employee.getCounter());
	}

	static void appointDean() {
		Faculty faculty = pickFaculty();
		if (faculty == null) return;
		Employee employee = pickEmployee("Employees:", Employee.class);
		if (employee == null) return;
		faculty.setDean(employee);
		System.out.println(employee.getName() + " is now the dean of " + faculty._name + ".");
	}

	static void attachResearcher() {
		Institute institute = pickInstitute();
		if (institute == null) return;
		Employee r = pickEmployee("Researchers:", ResearchAssociate.class);
		if (r == null) return;
		institute.addResearcher((ResearchAssociate) r);
		System.out.println(r.getName() + " is attached to " + institute._name + ".");
	}

	static void createProject() {
		String name = readLine("Project name: ");
		Date start = readDate("Start date");
		Date end = readDate("End date");
		projects.add(new Project(name, start, end));
		System.out.println("Project created.");
	}

	static void joinProject() {
		List<String> labels = new ArrayList<String>();
		for (Project p : projects) {
			labels.add(p._name);
		}
		int i = pick("Projects:", labels);
		if (i < 0) return;
		Employee r = pickEmployee("Researchers:", ResearchAssociate.class);
		if (r == null) return;
		int hours = readInt("Hours: ");
		((ResearchAssociate) r).joinProject(projects.get(i), hours);
		System.out.println(r.getName() + " joined the project for " + hours + " hours.");
	}

	static void createCourse() {
		String name = readLine("Course name: ");
		int id = readInt("Course ID: ");
		int hours = readInt("Hours per week: ");
		courses.add(new Course(name, id, hours));
		System.out.println("Course created.");
	}

	static void assignLecturer() {
		List<String> labels = new ArrayList<String>();
		for (Course c : courses) {
			labels.add(c.getInfo());
		}
		int i = pick("Courses:", labels);
		if (i < 0) return;
		Employee l = pickEmployee("Lecturers:", Lecturer.class);
		if (l == null) return;
		((Lecturer) l).assignToCourse(courses.get(i));
		System.out.println(l.getName() + " teaches " + courses.get(i)._name + ".");
	}

	static void showStructure() {
		System.out.println();
		System.out.println("University: " + university._name);
		for (Faculty f : university._faculties) {
			String dean = (f.getDean() == null) ? "not appointed" : f.getDean().getName();
			System.out.println("  Faculty: " + f._name + " (dean: " + dean + ")");
			for (Institute inst : f._institutes) {
				System.out.println("    Institute: " + inst._name + ", " + inst._address);
				for (ResearchAssociate r : inst._researchers) {
					System.out.println("      - " + r.getName() + ", " + r.getPosition()
							+ ", field: " + r._fieldOfStudy);
				}
			}
		}
		System.out.println("Employees (" + Employee.getCounter() + "):");
		for (Employee e : employees) {
			System.out.println("  " + e._ssNo + " " + e.getName() + " <" + e._email + "> " + e.getPosition());
		}
		System.out.println("Projects:");
		for (Project p : projects) {
			System.out.println("  " + p._name + " " + DATE_FORMAT.format(p._start) + " .. "
					+ DATE_FORMAT.format(p._end) + ", total hours: " + p.getTotalHours());
			for (Participation part : p._participations) {
				System.out.println("    - " + part._researchAssociate.getName() + ": " + part._hours + " h");
			}
		}
		System.out.println("Courses:");
		for (Course c : courses) {
			StringBuilder who = new StringBuilder();
			for (Lecturer l : c._teaches) {
				if (who.length() > 0) who.append(", ");
				who.append(l.getName());
			}
			System.out.println("  " + c.getInfo() + (who.length() > 0 ? ", lecturers: " + who : ""));
		}
	}

	static void loadDemoData() {
		try {
			Faculty cs = new Faculty("Computer Science");
			university.addFaculty(cs);
			Institute is = new Institute("Information Systems", "Universitetskaya pl. 1, Voronezh");
			Institute se = new Institute("Software Engineering", "Universitetskaya pl. 1, Voronezh");
			cs.addInstitute(is);
			cs.addInstitute(se);

			AdministrativeEmployee admin = new AdministrativeEmployee(1001, "Anna Petrova", "a.petrova@uni.example");
			ResearchAssociate researcher = new ResearchAssociate(1002, "Ivan Sidorov", "i.sidorov@uni.example", "Databases");
			Lecturer lecturer = new Lecturer(1003, "Olga Smirnova", "o.smirnova@uni.example", "Software engineering");
			employees.add(admin);
			employees.add(researcher);
			employees.add(lecturer);

			cs.setDean(lecturer);
			is.addResearcher(researcher);
			is.addResearcher(lecturer);
			se.addResearcher(lecturer);

			Project project = new Project("Requirements tool", DATE_FORMAT.parse("2026-01-01"), DATE_FORMAT.parse("2026-12-31"));
			projects.add(project);
			researcher.joinProject(project, 120);
			lecturer.joinProject(project, 60);

			Course course = new Course("UML modeling", 101, 4);
			courses.add(course);
			lecturer.assignToCourse(course);
			System.out.println("Demo data loaded.");
		} catch (ParseException e) {
			System.out.println("Demo data error: " + e.getMessage());
		}
	}
}
