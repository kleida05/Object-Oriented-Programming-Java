package tuc.owner;

import tuc.PropertyTitlesSortedList;

public abstract class Owner {
	
	private String ownerName;
	private int afmOwner;
	private PropertyTitlesSortedList oList;
	
	public Owner(String ownerName,int afm) {
		this.ownerName = ownerName;
		this.afmOwner = afm;
		this.oList=new PropertyTitlesSortedList();
	}
	
	public String getNameOwner() {return ownerName;}
	public int getAfm() {return afmOwner;}
	public PropertyTitlesSortedList getOList() {return oList;}
	
	public void setNameOwner(String ownerName) {this.ownerName = ownerName;}
	public void setAfm(int afm) {this.afmOwner = afm;}

	
    public abstract void print();
	
	public abstract String toString();

}
