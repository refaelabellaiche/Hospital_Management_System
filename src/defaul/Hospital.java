package defaul;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class Hospital implements Iterable<Patient>{
	
	private String name;
	private Doctor[] doctors;
	private int idx; 
	
	public Hospital(String name, int size) {
		this.name = name;
		this.doctors = new Doctor[size];
		this.idx = 0;
	 }
	
	public void addDoctor(Doctor d) {
		if (idx < doctors.length) 
			doctors[idx++] = d;	
	}
	
	 public String toString() {
		 StringBuilder sb = new StringBuilder();
		 sb.append("Hospital: ").append(this.name).append("\n");
		 sb.append("Doctors list:\n"); 
		 for(int i = 0; i < idx; i++) {
			 sb.append(" - ").append(doctors[i].toString());
			 if ( i < idx - 1)
				 sb.append("\n");
		 }
		 return sb.toString();
	 }
	
	@Override
	public Iterator <Patient> iterator(){
		return new HospitalIterator();
	}
	
	public void seniorPatients(int ageLimit) {
		System.out.println("\n[FILTERING: Patients aged " + ageLimit + "+]");
		boolean found = false;
		
		//we use the iterator to see if it works
		for(Patient p : this) {
			if (p.getAge() >= ageLimit) {
				System.out.println(" - Senior found: " + p.getName() + "(" + p.getAge() + " years old.)");
				found = true;
			}
		}
		if (!found) 
			System.out.println("No patients of age " + ageLimit + "+.\n");
			
	}
	 

	
//With the iterator we are able to go through all the patients of the hospital no matter which doctor
	private  class HospitalIterator implements Iterator <Patient> {
		private int doctorIdx = 0;
		private int patientIdx = 0;
	
	
		public boolean hasNext() {
			//if the current doctor doesn't have any more patient we go to the next dr.
			while (doctorIdx < idx && (doctors[doctorIdx] == null || patientIdx >= doctors[doctorIdx].getIdx())) {
				doctorIdx++;
				patientIdx = 0;
			}
			return doctorIdx < idx;
		}
	
		public Patient next() {
			if (!hasNext()) {
				throw new NoSuchElementException();
			}	
			//we take the current patient
			return doctors[doctorIdx].getPatients()[patientIdx++];
		}
		
	}
	
	
	 
}
	 



