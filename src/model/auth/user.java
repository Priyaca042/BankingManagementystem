package model.auth;

public class user {

	private String username;
	private String password;
	public user(String username, String password, String role) {
		super();
		this.username = username;
		this.password = password;
		this.role = role;
	}
	private String role;
}
