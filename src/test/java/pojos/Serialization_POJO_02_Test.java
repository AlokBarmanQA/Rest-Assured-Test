package pojos;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Serialization_POJO_02_Test {

	@Test
	public void createJSONFromPOJOClass() {
		// create an object of POJO class
		Serialization_POJO_02 pojo02 = new Serialization_POJO_02("Alok", "Barman", "Male", 40, 1000.11, false);

		// convert a java class object to a JSON payload as string
		ObjectMapper objectMapper = new ObjectMapper();
		try {
			String pojo02Json = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(pojo02);
			System.out.println(pojo02Json);
		} catch (JsonProcessingException e) {
			e.printStackTrace();
		}
	}
	@Test
	public void getPOJOFromJSONObject() throws JsonProcessingException {
		Serialization_POJO_02 pojo02 = new Serialization_POJO_02("Alok", "Barman", "Male", 40, 1000.11, false);
		
		ObjectMapper objectMapper = new ObjectMapper();

		String pojo02Json = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(pojo02);
		
		// converting JSON string to Class object
		Serialization_POJO_02 classObject = objectMapper.readValue(pojo02Json, Serialization_POJO_02.class);
		System.out.println("First name of employee: "+classObject.getFirstName());
		System.out.println("Last name of employee: "+classObject.getLastName());
		System.out.println("Age of employee: "+classObject.getAge());
		System.out.println("Gender of employee: "+classObject.getGender());
		System.out.println("Salary of employee: "+classObject.getSalary());
		System.out.println("Marital Status of employee: "+classObject.isMarried());
	}
}
