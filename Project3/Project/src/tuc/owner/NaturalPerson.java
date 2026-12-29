package tuc.owner;

import java.util.Date;

public class NaturalPerson extends Owner  {
	
	private String addressPerson;
	private Date birthdayPerson;
	
	public NaturalPerson(String name, int afm,String addressPerson,Date birthdayPerson) {
		super(name,afm);
		this.addressPerson=addressPerson;
		this.birthdayPerson=birthdayPerson;
	}
	
	public void print() {
		System.out.println("Owner>NaturalPerson "+this.toString());
	}
     
	public String getAddressPerson() {return addressPerson;}
	public Date getBirthdayPerson() {return birthdayPerson;}
	
	public void setAddressPerson(String addressPerson) {this.addressPerson = addressPerson;}
	public void setBirthdayPerson(Date birthdayPerson) {this.birthdayPerson = birthdayPerson;}
	
	public String toString() {
		return "Όνομα ιδιοκτήτη :" + getNameOwner() + "\t\tΑΜΦ:" + getAfm() + "\t\tΔιεύθυνση:" + getAddressPerson()+"\t\tHμερομηνία γέννησης:" + getBirthdayPerson();

	}

}
