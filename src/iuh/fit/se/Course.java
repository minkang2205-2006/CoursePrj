package iuh.fit.se;

public class Course {
	private String id;
	private String department;
	private int credit;
	private String title;

	public Course(String id, int credit, String title, String department) {
		this.setId(id);
		this.setCredit(credit);
		this.setTitle(title);
		this.setDepartment(department);
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		if (id != null && id.length() >= 3 && id.matches("[a-zA-Z0-9]+"))
			this.id = id;
		else
			throw new IllegalArgumentException("ID must be at least 3 characters and only contain letters or digits.");
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public int getCredit() {
		return credit;
	}

	public void setCredit(int credit) {
		if (credit > 0)
			this.credit = credit;
		else
			throw new IllegalArgumentException("Credit must be greater than 0.");
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		if (title != null && !title.isEmpty())
			this.title = title;
		else
			throw new IllegalArgumentException("Title must not be empty.");
	}

	public String toString() {
		return String.format("%-10s %-20s %-5d %-15s", id, title, credit, department);
	}
}

