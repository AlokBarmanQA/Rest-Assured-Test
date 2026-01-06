package pojo_json_jackson_api_02;

public class Student {

	private int id;
	private String name;
	private String skill;
	
	public Student() {
		super();
	}

	public Student(int id, String name, String skill) {
		super();
		this.id = id;
		this.name = name;
		this.skill = skill;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getSkill() {
		return skill;
	}

}
