package defaul;
import java.util.Objects;

public class Patient {
	private String name;
	private int age;
	
	public Patient(String name, int age) {
		this.name = name;
		this.age = age;
	  }
	
	public Patient (Patient other) {
		this.name = other.name;
		this.age = other.age;
	}

	@Override
	public String toString() {
		return "{" + this.name + "," + this.age + "}";
	}
	
	@Override
	public boolean equals(Object o) {
		//first we need to make sure the object to compare is a patient
		if( o == this) return true;
		if( o == null) return false;
		if(getClass() != o.getClass()) return false;
		
		Patient other = (Patient) o;
		return this.age == other.age && Objects.equals(name,  other.name);
	}

	public String getName() { return name; }
	public int getAge() { return age; }
	
}
