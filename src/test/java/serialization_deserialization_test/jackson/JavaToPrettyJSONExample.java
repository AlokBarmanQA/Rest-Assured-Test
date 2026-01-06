package serialization_deserialization_test.jackson;
import java.io.File;
import java.io.IOException;

import org.codehaus.jackson.JsonGenerationException;
import org.codehaus.jackson.map.JsonMappingException;
import org.codehaus.jackson.map.ObjectMapper;
public class JavaToPrettyJSONExample {

	public static void main(String[] args)
	{
		Employee employee = new Employee(1, "Alok", "Barman");
		ObjectMapper mapper = new ObjectMapper();
		try
		{
			mapper.writerWithDefaultPrettyPrinter().writeValue(new File("C:/Users/alokb/OneDrive/Desktop/selenium/employee1.json"), employee);
		} catch (JsonGenerationException e)
		{
			e.printStackTrace();
		} catch (JsonMappingException e)
		{
			e.printStackTrace();
		} catch (IOException e)
		{
			e.printStackTrace();
		}
	}
}
