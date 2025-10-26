package zamestnanci;

import java.util.ArrayList;

public abstract class Person {
	private String name;
	private String password;
	private PersonState personState = PersonState.IDLE;
	private ArrayList<String> availableCommands = new ArrayList<>();
	
	public Person(String pName, String pPw)
	{
		this.name = pName;
		this.password = pPw;
	}
	
	public String getPw()
	{
		return this.password;
	}
	
	public String getName()
	{
		return this.name;
	}
	
	public String toString() {
		return this.getName();
	}

	public PersonState getPersonState() {
		return personState;
	}

	public void setPersonState(PersonState personState) {
		this.personState = personState;
	}

	public ArrayList<String> getAvailableCommands() {
		return availableCommands;
	}

	public void addCommand(String command) {
		this.availableCommands.add(command);
	}
	
}
