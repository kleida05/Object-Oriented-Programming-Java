package recipe;


import java.util.Vector;

public class Doctor {
    
	
	private String doctorFirstName;
	private String doctorLastName;
	private String specialty;
	private String doctorCode;
	
	private Vector<Prescription> presDoctor;
		
	public Doctor() {
		this.presDoctor = new Vector<Prescription>();
		
	}
	public Doctor(String doctorFirstName,String doctorLastName ,String specialty,String doctorCode){
		this.doctorFirstName=doctorFirstName;
		this.doctorLastName=doctorLastName;
		this.specialty=specialty;
		this.doctorCode=doctorCode;
		this.presDoctor = new Vector<Prescription>();
	  }

	   // get methods
	
		 public String getDoctorFirstName(){return doctorFirstName;}
		 public String getDoctorLastName(){return doctorLastName;}
		 public String getSpecialty(){return specialty;}
		 public String getDoctorCode(){return doctorCode;}
		
		 // set methods
		
	      public void setDoctorFirstName(String name){doctorFirstName=name;}
		  public void setDoctorLastName(String lastName){doctorLastName=lastName;}
		  public void setSpecialty(String speciality){specialty=speciality;}
		  public void setDoctorCode(String code){doctorCode=code;}
			
			

			public Vector<Prescription> getPresDoctor() {
				return presDoctor;
			}
			
			
			public void printDoc(){
				System.out.println("Doctor first name: "+this.doctorFirstName + "\t  last name: " + this. doctorLastName + "\t specialty :" + this.specialty + "\t code: :" + this.doctorCode);
			}
			
			public void printDocPres () {
				 for (int i=0;i<this.presDoctor.size(); i++){
					  this.presDoctor.get(i).printPres(); }
					 
			}
				 
			 
			}
