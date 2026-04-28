package defaul;

public class Doctor {

	 private String name;
	 private Patient[] patients;
	 private int idx;
	 
	 public Doctor(String name, int size)     
	 {
		 this.name = name;
		 this.patients = new Patient[size];
		 this.idx = 0;
	 }
	 
//Copy Constructor (Deep Copy)
	 public Doctor (Doctor other) {
		 if (other ==null) return;
		 
		 this.name = other.name;
		 this.idx = other.idx;
		 this.patients = new Patient[other.patients.length];
		 for(int i = 0; i<other.idx; i++) {
			 Patient p = other.patients[i];
			 this.patients[i] = new Patient (p);
		 }
	 }
	 
	 
//We are using a StringBuilder in order to have a more optimal code
	 @Override
	 public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("[").append(this.name).append(":");
		for(int i = 0; i < idx; i++) {
			sb.append(patients[i].toString());
			if ( i< idx - 1) 
				sb.append(", ");
		}
		sb.append("]");
		return sb.toString();
		
	 }
	 
	 public boolean equals(Object o) {
		 
		//first we need to make sure the object to compare is a patient
		if( o == this) return true;
		if( o == null) return false;
		if(getClass() != o.getClass()) return false;
		
		Doctor other = (Doctor) o;
		return this.name.equals(other.name) && this.contains(other) && other.contains(this);	
	 }
	 
//This method is to check if the patients are the same even though they are not in the same order
	 public boolean contains (Doctor d) {
		 if ( d.idx != this.idx) return false;
		 for(int i = 0; i < this.idx; i++) {
			 Boolean  found = false;
			 for ( int j = 0; j < d.idx;j++) {
				 if(this.patients[i].equals(d.patients[j])) { 
					 found = true;
					 break;
				 }
			 }
			 if (! found) return false;
		 }
		 return true;
	 }
	 
	 public int getIdx() { return idx; }
	 
	 public Patient[] getPatients() { return patients; }
	 
	 
	 public void addPatient(Patient p) {
		    if (idx < patients.length) {
		        this.patients[idx] = p;
		        idx++;
		    } else {
		        System.out.println("Error: Dr. " + this.name + " cannot take more patients.");
		    }
		}
	 
}


