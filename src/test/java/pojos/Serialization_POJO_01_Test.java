package pojos;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Serialization_POJO_01_Test {

	@Test
	public void createJSONFromPOJOClass() {
		// create an object of POJO class
		Serialization_POJO_01 pojo01 = new Serialization_POJO_01();
		// set values
		pojo01.setFirstName("Alok");
		pojo01.setLastName("Barman");
		pojo01.setAge(40);
		pojo01.setGender("Male");
		pojo01.setSalary(10000.55);
		pojo01.setMarried(true);
		// convert a java class object to a JSON payload as string
		ObjectMapper objectMapper = new ObjectMapper();
		try {
			String pojo01Json = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(pojo01);
			System.out.println(pojo01Json);
		} catch (JsonProcessingException e) {
			e.printStackTrace();
		}
	}
	@Test
	public void getPOJOFromJSONObject() throws JsonProcessingException {
		Serialization_POJO_01 pojo01 = new Serialization_POJO_01();
		
		pojo01.setFirstName("Alok");
		pojo01.setLastName("Barman");
		pojo01.setAge(40);
		pojo01.setGender("Male");
		pojo01.setSalary(10000.55);
		pojo01.setMarried(true);
		
		ObjectMapper objectMapper = new ObjectMapper();

		String pojo01Json = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(pojo01);
		
		// converting JSON string to Class object
		Serialization_POJO_01 classObject = objectMapper.readValue(pojo01Json, Serialization_POJO_01.class);
		System.out.println("First name of employee: "+classObject.getFirstName());
		System.out.println("Last name of employee: "+classObject.getLastName());
		System.out.println("Age of employee: "+classObject.getAge());
		System.out.println("Gender of employee: "+classObject.getGender());
		System.out.println("Salary of employee: "+classObject.getSalary());
		System.out.println("Marital Status of employee: "+classObject.isMarried());
	}
}
