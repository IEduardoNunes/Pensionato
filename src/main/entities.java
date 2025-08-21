package main;

public class entities {

	private String name;
	private String email;
	private int room;
	
	public entities(String name, String email, int room) {
		this.name = name;
		this.email = email;
		this.room = room;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	public String getName() {
		return this.name;
	}
	
	public void setEmail(String email) {
		this.email = email;
	}
	public String getEmail() {
		return this.email;
	}
	
	public void setRoom(int room) {
		this.room = room;
	}
	public int getRoom() {
		return this.room;
	}
}
