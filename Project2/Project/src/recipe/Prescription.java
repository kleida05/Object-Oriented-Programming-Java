package recipe;

import java.util.Date;
import java.util.Random;
import java.util.Vector;

public class Prescription {
	
	
    
	private int recipeCode;
	private Date recipeDate;
	private Date expirationDate;
	private Date executedDate;
	private Insured recipeInsured=new Insured();
	private Doctor  recipeDoctor=new Doctor();
	private double recipeCost;
	private Vector<Medicine> listOfMed;
	Random ud=new Random();
	DatePeriod pe;
	
	public Prescription() {
		
		this.listOfMed = new Vector<Medicine>();
		this.recipeCode = ud.nextInt(1000); 
	}

	public Prescription(Date executedDate,Insured recipeInsured,Doctor  recipeDoctor){
	
	    
	    this.recipeDate=recipeDate;
	    this.expirationDate=expirationDate;
	    this.executedDate=executedDate;
		this.recipeDoctor=recipeDoctor;
		this.recipeInsured=recipeInsured;
		this.recipeCost=(double)0.0;
		this.recipeCode = ud.nextInt(1000); 
		this.listOfMed = new Vector<Medicine>();
		}
	
	// get methods
	
	    public int getRecipeCode() {return recipeCode;}
		public Doctor getDoctor() {return recipeDoctor;}
		public Insured getInsured() {return recipeInsured;}
		public Date getDate() {return recipeDate;}
		public Date getExpirationDate() {return expirationDate;}
		public Date getExecutedDate() {return executedDate;}
		public double getRecipeCost() {return recipeCost;}

		public Vector<Medicine> getlistOfMed() {
			return listOfMed;
		}
		public String getPeriod(){
			String result = "";
			result += "From: ";
			result += this.recipeDate.toString();
			
			result += " Until: ";
			result += this.expirationDate.toString();
			
			return result;		
		}
		
		// set methods
		public void setRecipeCode(int recipeCode) {this.recipeCode = recipeCode;}
		public void setDoctor(Doctor doctor) {recipeDoctor = doctor;}
		public void setInsured(Insured insured) {recipeInsured = insured;}
		public void setDate(Date date) {recipeDate = date;}
		public void setExpirationDate(Date expDate) {expirationDate = expDate;}
		public void setExecutedDate(Date exeDate) {expirationDate = exeDate;}
		public void setRecipeCost(double cost) {recipeCost=cost;}
		
		
		
		public void printPres() {
			
			System.out.println("The prescription code:"+ this.recipeCode);
			System.out.println("The prescription doctor:"+ this.recipeDoctor);
			System.out.println("The prescription insured:"+ this.recipeInsured);
			System.out.println("The date creation of the prescription  :"+ this.recipeDate);
			System.out.println("The date period of the prescription  :"+ this.pe.toString());
			 for (int i=0;i<this.listOfMed.size(); i++){
				 System.out.println( this.listOfMed.get(i).getMedicineName()); 
				 }
				cost();
		}
		
      public void cost() {
        double totalCost=0.0;
        
    	  for (int i=0;i<this.listOfMed.size(); i++){
				totalCost=this.listOfMed.get(i).getMedicinePrice()+ this.listOfMed.get(i+1).getMedicinePrice(); 
				 }
    	  System.out.println("The cost of the medicines  :"+ totalCost+"euro");
    	 
      }
}
