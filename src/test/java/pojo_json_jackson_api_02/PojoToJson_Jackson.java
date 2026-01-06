package pojo_json_jackson_api_02;

import java.io.File;
import java.io.IOException;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class PojoToJson_Jackson {

	@Test
	public void pojo_to_json_convert_test() throws JsonGenerationException, JsonMappingException, IOException {
		//**Create ObjectMapper
		ObjectMapper mapper = new ObjectMapper();
		
		//**Create Object of Student class and set values
		Student studentObject = new Student(1001, "Alok Barman", "Selenium");
		
		//**Save Java Objects to a JSON File
		mapper.writeValue(new File("../Rest-Assured-Test/data/student.json"),studentObject);
		
		//**Convert Java Objects to JSON String
		// Normal print
		String jsonObject1 = mapper.writeValueAsString(studentObject);
		
		//Pretty print
		String jsonObject2 = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(studentObject);
		
		System.out.println(jsonObject1);
		System.out.println(jsonObject2);
	}

}
