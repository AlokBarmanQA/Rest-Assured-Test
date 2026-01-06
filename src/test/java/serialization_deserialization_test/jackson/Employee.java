package serialization_deserialization_test.jackson;

public class Employee {

	private Integer id;
	private String firstName;
	private String lastName;

	
	public Employee() {
		super();
	}


	public Employee(Integer id, String firstName, String lastName) {
		super();
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
	}


	@Override
	public String toString() {
		return "Employee [id=" + id + ", firstName=" + firstName + ", lastName=" + lastName + "]";
	}
	
	
}
