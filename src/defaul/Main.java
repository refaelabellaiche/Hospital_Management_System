package defaul;

public class Main {

	    public static void main(String[] args) {
	        System.out.println("--- HOSPITAL MANAGEMENT SYSTEM DEMO ---");

	        // 1. Creating Patients
	        Patient p1 = new Patient("John Miller", 30);
	        Patient p2 = new Patient("Sarah Jenkins", 45);
	        Patient p3 = new Patient("Robert Wilson", 70);
	        Patient p4 = new Patient("Emily Davis", 22);

	        // 2. Creating Doctors
	       
	        Doctor doc1 = new Doctor("Dr. Meredith Grey", 5);
	        doc1.addPatient(p1);
	        doc1.addPatient(p2);

	        Doctor doc2 = new Doctor("Dr. Derek Shepherd", 3);
	        doc2.addPatient(p3);
	        
	        Doctor doc3 = new Doctor("Dr. Cristina Yang", 4);
	        doc3.addPatient(p4);

	        // 3. Creating the Grey Sloan Memorial Hospital
	        Hospital hospital = new Hospital("Grey Sloan Memorial", 10);
	        hospital.addDoctor(doc1);
	        hospital.addDoctor(doc2);
	        hospital.addDoctor(doc3);

	        // --- TEST 1: DISPLAY (toString using StringBuilder) ---
	        System.out.println("\n[INITIAL HOSPITAL STATE]");
	        System.out.println(hospital);

	        // --- TEST 2: DEEP COPY TEST ---
	        System.out.println("\n[DEEP COPY TEST - CLONING A DOCTOR]");
	        Doctor docClone = new Doctor(doc1); 
	        System.out.println("Clone of Dr. Meredith Grey created.");
	        
	        System.out.println("Are they equal in content? " + docClone.equals(doc1));
	        System.out.println("Are they the same object in memory? " + (docClone == doc1 ? "YES (Fail)" : "NO (Success - Deep Copy verified)"));

	        // --- TEST 3: ITERATOR TEST ---
	        System.out.println("\n[ITERATOR TEST - LISTING ALL PATIENTS]");
	        System.out.println("Walking through every patient in Grey Sloan Memorial:");
	        
	        int count = 1;
	        for (Patient p : hospital) { 
	            System.out.println("Patient #" + count + ": " + p);
	            count++;
	        }

	        // --- TEST 4: EQUALS TEST (Order independence) ---
	        System.out.println("\n[EQUALS TEST - PATIENT ORDER]");
	        Doctor doc4 = new Doctor("Dr. Meredith Grey", 5);
	        doc4.addPatient(p2); // Sarah first
	        doc4.addPatient(p1); // John second (Reverse of doc1)
	        
	        System.out.println("Meredith (Order A) vs Meredith (Order B): " + (doc1.equals(doc4) ? "MATCH (Correct Logic)" : "MISMATCH (Error)"));
	        
	     // --- TEST 5: FILTERING (Business Logic) ---
	     // Let's find patients older than 60 (like Robert Wilson)
	     hospital.seniorPatients(60);
	        
	        System.out.println("\n--- END OF DEMONSTRATION ---");
	    }
	

}
