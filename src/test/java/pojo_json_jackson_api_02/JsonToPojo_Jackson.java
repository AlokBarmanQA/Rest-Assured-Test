package pojo_json_jackson_api_02;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonToPojo_Jackson {

	@Test
	public void json_to_pojo_convert_test() {
		//**Create ObjectMapper
		ObjectMapper mapper = new ObjectMapper();

		try {
			//**Extract JSON format data from a file and convert it to plain Java object using ObjectMapper
			FileInputStream fisObject = new FileInputStream(new File("../Rest-Assured-Test/data/student.json"));
			Student studentObject = mapper.readValue(fisObject, Student.class);

			// print POJOs
			System.out.println("Student ID: "+studentObject.getId());
			System.out.println("Student Name: "+studentObject.getName());
			System.out.println("Student Skill: "+studentObject.getSkill());
			fisObject.close();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (JsonParseException e) {
			e.printStackTrace();
		} catch (JsonMappingException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
