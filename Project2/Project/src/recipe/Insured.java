package recipe;

import java.util.Vector;

public class Insured {

	private String insuredFirstName;
	private String insuredLastName;
	private String insuredAmka;
	
	private Vector<Prescription> presInsured;
	
	public Insured() {this.presInsured = new Vector<Prescription>();}
	
	public Insured(String insuredFirstName,String insuredLastName,String insuredAmka){
		this.insuredFirstName=insuredFirstName;
		this.insuredLastName=insuredLastName;
		this.insuredAmka=insuredAmka;
		this.presInsured = new Vector<Prescription>();
	}
	
	
	//get methods
	
	public String getInsuredFirstName() {return insuredFirstName;}
	public String getInsuredLastName() {return insuredLastName;}
	public String getInsuredAmka() {return insuredAmka;}
	
	// set methods
	
	public void setInsuredFirstName(String name){insuredFirstName=name;}
	public void setInsuredLastName(String lastName){insuredLastName=lastName;}
	public void setInsuredAmka(String amka){insuredAmka=amka;}
	
	public Vector<Prescription> getPresInsured() {
		return presInsured;
	}
	

	public void printIn(){
		System.out.println("Insured first name: "+this.insuredFirstName+ "\t  last name: " + this. insuredLastName  + "\t amka: :" + this.insuredAmka);
	}
	
	public void printInPres () {
		 for (int i=0;i<this.presInsured.size(); i++){
			  this.presInsured.get(i).printPres(); }
			 
	}
		
	
}
