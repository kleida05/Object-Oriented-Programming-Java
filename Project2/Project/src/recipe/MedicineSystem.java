package recipe;

import java.util.Date;
import java.util.Random;
import java.util.Vector;
import java.util.Calendar;


public class MedicineSystem {
	
	private static StandardInputRead sIn = new StandardInputRead();
	
	private String healthSystem;
	private String urlSystem;
	
	private Vector<Medicine> listOfMedicines;
	private Vector<Prescription> listOfPrescriptions;
	private Vector<Doctor> listOfDoctors;
	private Vector<Insured>listOfInsured;
	
	 public MedicineSystem() {
		 
		listOfMedicines = new Vector<Medicine>();
		listOfDoctors = new Vector<Doctor>();
		listOfInsured = new Vector<Insured>();
		listOfPrescriptions=new Vector<Prescription>();}
	
 public MedicineSystem(String healthSystem,String urlSystem){ 
	 
	    this.healthSystem=healthSystem ;
		this.urlSystem=urlSystem;
		listOfMedicines = new Vector<Medicine>();
		listOfDoctors = new Vector<Doctor>();
		listOfInsured = new Vector<Insured>();
		listOfPrescriptions=new Vector<Prescription>();
		
	 }
	 
   // set methods
	   
       public void setHealthSystem(String health){healthSystem=health;}
	   public void setUrlSystem(String url){urlSystem=url;}
	   
  // get methods
	   
	   public String getHealthSystem(){return healthSystem;}
	   public String getUrlSystem(){return urlSystem;}
	   
	   public Vector<Doctor> getListOfDoctors() {
			return listOfDoctors;
		}

		public Vector<Medicine> getListOfMedicines() {
			return listOfMedicines;
		}

		public Vector<Insured> getListOfInsured() {
			return listOfInsured;
			
		}
			
		public Vector<Prescription> getListOfPrescriptions() {
				return listOfPrescriptions;
		}
   //add
		public void addMedicine(Medicine m) {
			listOfMedicines.add(m);
		}

		public void addDoctor(Doctor d) {
			listOfDoctors.add(d);
		}

		public void addInsured(Insured i) {
			listOfInsured.add(i);
		}


		public void addPrescription(Prescription p) {
			listOfPrescriptions.add(p);
		} 
		
	

		public Insured findInsured(String code2) {
			for (int j = 0; j < this.listOfInsured.size(); j++) {
				Insured i = this.listOfInsured.get(j);
				if (i.getInsuredAmka().equals(code2)) {
					return i;
				}
			}
			return null;
		}
		public Doctor findDoctor(String code3) {
			for (int i = 0; i < this.listOfDoctors.size(); i++) {
				Doctor d = this.listOfDoctors.get(i);
				if (d.getDoctorCode().equals(code3)) {
					return d;
				}
			}
			return null;
		}
		

		public void printData() {
			int choice = 0;
			
			while(choice < 1 || choice > 4)
				{choice = printDataMenu();}
			
			
			// select a choice
			switch(choice) {
				// print doctors
				case 1:
					printDoctors();
					break;
				// print insured
				case 2:
					printInsured();
					break;
				// print all medicines
				case 3:
					printMedicines();
					break;
				// print all prescriptions
				case 4:
					printPrescriptions();
					break;
			}
		}
		
		public void insertPatient() {
			// create a new doctor
			System.out.println("Creating a new Patient!\n");
			
			String fname = sIn.readString("\nPatient first name: ");
			String lname = sIn.readString("\nPatient last name: ");
			String code = sIn.readString("\nPatient last name: ");
			
			// create it
			Insured p = new Insured(fname, lname,code);
		
			
			p.printIn();
		}
		public void insertMedicine() {
			
			
			// create a new medicine
			System.out.println("Creating a new medicine!\n");
			
			String medName = sIn.readString("\nEnter the medicine name: ");
			while(medName.equals(""))
				{medName = sIn.readString("\nEnter the medicine name: ");}
			
			// price
			double medPrice = sIn.readPositiveFloat("\nEnter medicine price: ");
			while(medPrice <= 0)
				{medPrice = sIn.readPositiveFloat("\nEnter medicine price: ");}
			//code
			String code = sIn.readString("\nEnter the medicine code : ");
			Medicine m = new Medicine(medName, medPrice, code);
			
			
			m.printMed();
			
			return;
		}
		
		public void insertDoctor() {
			// create a new doctor
			System.out.println("Creating a new doctor!\n");
			
			String fname = sIn.readString("\nDoctor first name: ");
			String lname = sIn.readString("\nDoctor last name: ");
			String specialty = sIn.readString("\nDoctor specialty name: ");
			String code = sIn.readString("\nDoctor last name: ");
			// create it
			Doctor d = new Doctor(fname, lname,specialty, code);
			
			
			d.printDoc();
		}
		
		public void insertPrescription() {
			
			
			
			if(getListOfMedicines().size() == 0) 
				{System.out.println("\nYou can't add a prescription when you have no medicines!!\n");return;}
			
			// create a prescription
			
			if(getListOfInsured().size() == 0) 
				{System.out.println("\nYou can't add a prescription when you have no patients!!");return;}
			
			if(getListOfDoctors().size() == 0)
				{System.out.println("\nYou can't add a prescription when you have no doctors!!"); return;}
			
			// get the patient that the subscription will be in
			
			// print all the patients
			for(int i = 0; i < getListOfInsured().size(); i++) 
				{getListOfInsured().get(i).printIn();}
			
			try {
			
				String code = sIn.readString("\nPatient last name: ");
			
			Insured recipeInsured = null;
			
			int p1 = 0;
			for(p1 = 0; p1 < getListOfInsured().size(); p1++) {
				// equal
				if(getListOfInsured().get(p1).getInsuredAmka().compareTo(code) == 0) {
					System.out.println("\n\tPatient found! Adding it");
					recipeInsured = new Insured(getListOfInsured().get(p1).getInsuredFirstName(), 
							getListOfInsured().get(p1).getInsuredLastName(), 
							getListOfInsured().get(p1).getInsuredAmka());
					break;
				}
			}
			
			// check what we got
			if(recipeInsured == null) 
				{System.out.println("\nNo patient found! Can't add it!"); return;}
			
			// print all the doctors
			for(int i = 0; i < getListOfDoctors().size(); i++) 
				{getListOfDoctors().get(i).printDoc();}
			
			// now adding the doctor
			code = sIn.readString("\nPlease enter the Doctor code you want to add: ");
			
			Doctor presDoc = null;
			

			for(p1 = 0; p1 < getListOfDoctors().size(); p1++) {
				// equal
				if(getListOfDoctors().get(p1).getDoctorCode().compareTo(code) == 0) {
					System.out.println("\n\tDoctor found! Adding it");
					presDoc = new Doctor(getListOfDoctors().get(p1).getDoctorFirstName(), 
							getListOfDoctors().get(p1).getDoctorLastName(), 
							getListOfDoctors().get(p1).getSpecialty(),
					         getListOfDoctors().get(p1).getDoctorCode());
					break;
				}
			}
			
			// check what we got
			if(presDoc == null) 
				{System.out.println("\nNo Doctor found! Can't add it!"); return;}
			
			// now get the date!
			Date dateString = sIn.readDate("\nPlease enter a prescription date (dd/mm/yyyy): ");
			
			
			// create a temporary prescription
			Prescription pres = new Prescription (dateString,presDoc, recipeInsured);
			
			
			// get the medicine wanted (print them first)
			for(int i = 0; i < getListOfMedicines().size(); i++) 
				{getListOfMedicines().get(i).printMed();}
			
			//Prescription pres = new Prescription(doctor, patient)
			
			// now add the medicines
			for(int j = 0; j < 4; j++) {
				// get the string
			String	code1 = sIn.readString("\nPlease enter the medicine CODE you want to add: ");
				
				// now search for that UUID
				for(p1 = 0; p1 < getListOfMedicines().size(); p1++) {
					// equal
					if(getListOfMedicines().get(p1).getMedicineCode().compareTo(code1) == 0) {
						System.out.println("\n\tMedicine found! \n");
						
					}
				}
				
				String sel = sIn.readString("\nYou want to continue adding more medicines? (y/n): ");
				
				if(sel.equalsIgnoreCase("n"))
					{break;}
			}
			
			// now add the prescription
			getListOfPrescriptions().add(pres);
			
			
			} catch (Exception e) {
				System.out.println("\nException Occured . Returning to main menu\n");
			}
			
		}
		

		public void printInsured() {
			if(getListOfInsured().size() == 0)
				{System.out.println("\nYou can't print patients when you have no patients!!");return;}
			
			for(int i = 0; i < getListOfInsured().size(); i++) 
			{getListOfInsured().get(i).printIn();}		
		}
		
		public void printDoctors() {
			if(getListOfDoctors().size() == 0)
			{System.out.println("\nYou can't print doctors when you have no doctors!!");return;}
			for(int i = 0; i < getListOfDoctors().size(); i++) 
			{getListOfDoctors().get(i).printDoc();}
		}
		
		public void printMedicines() {
			

			
			if(getListOfMedicines().size() == 0)
				{System.out.println("\nYou need to have some medicines in order to print!"); return;}
			
			for(int i = 0; i < getListOfMedicines().size(); i++) 
			{getListOfMedicines().get(i).printMed();}
		}
		
		public void printPrescriptions() {
		
			if(getListOfPrescriptions().size() == 0)
				{System.out.println("\nYou need to have at least one prescription to print it!"); return;}
			
			for(int i = 0; i < getListOfPrescriptions().size(); i++)
				{getListOfPrescriptions().get(i).printPres();}
		
		}
		
		
	
		
			/*
		 * Print the data printing menu 
		 */
		public int printDataMenu() {
			System.out.println("\nPrinting Data, please select what you want to print: \n");
			
			System.out.println("\t1) Print all doctors");
			System.out.println("\t2) Print all patients");
			System.out.println("\t3) Print all Medicines");
			System.out.println("\t4) Print all Prescriptions");
			
			return (sIn.readPositiveInt("\nPlease enter your choice: "));
		}
		
		
		public void deleteInsured() {
			if(getListOfInsured().size() == 0)
				{System.out.println("\nYou can't delete patients when you have no insured!!");return;}
			 String amka;
			// now select the patient
		   amka = sIn.readString("\nPlease enter the Patient amka you want to delete: ");
			
			
			int p1 = 0;
			for(p1 = 0; p1 < getListOfInsured().size(); p1++) {
				// equal
				if(getListOfInsured().get(p1).equals(amka)) {
					System.out.println("\n\tPatient found! Deleting it ");
					
					getListOfInsured().remove(p1);
					return;
				}
			}
			
			System.out.println("\nPatient not found!\n");
		}
}