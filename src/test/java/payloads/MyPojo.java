package payloads;

public class MyPojo {

	private String user;
	private String role;
	private String[] resource_permissions;
	private String[] database_permissions;
	
	public String getUser() {
		return user;
	}
	public void setUser(String user) {
		this.user = user;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public String[] getResource_permissions() {
		return resource_permissions;
	}
	public void setResource_permissions(String[] resource_permissions) {
		this.resource_permissions = resource_permissions;
	}
	public String[] getDatabase_permissions() {
		return database_permissions;
	}
	public void setDatabase_permissions(String[] database_permissions) {
		this.database_permissions = database_permissions;
	}
	
}
