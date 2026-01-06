package payloads_jira;

public class Payload {

	String summary;
	String description;
	Project project;
	Issuetype issuetype;
	public Payload(Project project, String summary, String description, Issuetype issuetype) {
		
		this.project = project;
		this.summary = summary;
		this.description = description;
		this.issuetype = issuetype;
	}
	public String getSummary() {
		return summary;
	}
	public void setSummary(String summary) {
		this.summary = summary;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Project getProject() {
		return project;
	}
	public void setProject(Project project) {
		this.project = project;
	}
	public Issuetype getIssuetype() {
		return issuetype;
	}
	public void setIssuetype(Issuetype issuetype) {
		this.issuetype = issuetype;
	}
	
}
