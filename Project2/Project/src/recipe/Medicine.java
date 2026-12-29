package recipe;

import java.util.Vector;

public class Medicine {
	
	private String medicineName;
	private double medicinePrice;
	private  String medicineCode;
	
    private Vector<Prescription>presMedicines;
    
    public Medicine() {this.presMedicines = new Vector<Prescription>();}
	
	public Medicine(String medicineName,double medicinePrice,String medicineCode){
		
		this.medicineName=medicineName;
		this.medicinePrice=medicinePrice;
		this.medicineCode=medicineCode;
		this.presMedicines = new Vector<Prescription>();
	}
   

	// get methods
	
	public String getMedicineName() {return medicineName;}
	public double getMedicinePrice(){return medicinePrice;}
	public String getMedicineCode() {return medicineCode;}
	
	//set methods
	
	public void setMedicineName(String name){medicineName=name;}
	public void setMedicinePrice(double price){medicinePrice=price;}
	public void setMedicineCode(String code){medicineCode=code;}
	
	public Vector<Prescription>  getPresMedicines(){return presMedicines ;}
	


	public void printMed(){
		System.out.print("Medicine Name: "+this.medicineName+ "\t Medicine Price: " + this.medicinePrice+ "\t Medicine Code: " + this.medicineCode);
	}
	public void printInPres () {
		 for (int i=0;i<this.presMedicines.size(); i++){
			  this.presMedicines.get(i).printPres(); }
			 
	}
}

