package payloads_jira;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Post_Request_Test_Main {

	public static void main(String[] args) throws JsonProcessingException {
		
		Project project = new Project("TEST");
		
		Issuetype issuetype = new Issuetype("TASK");
		
		Payload payload = new Payload(project, "REST ye merry gentlemen.", "Creating of an issue using project keys and issue type names using the REST API", issuetype);
		
		Fields fields = new Fields(payload);
		
		ObjectMapper mapper = new ObjectMapper();
		
		String myissue = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(fields);
		
		System.out.println(myissue);
	}
}
