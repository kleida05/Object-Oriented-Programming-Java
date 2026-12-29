package tuc.owner;



public class Business extends Owner {
	
	private String addressBusiness;
	private String nameRepres;
	
	public Business(String name, int afm,String addressBusiness,String nameRepres ) {
		super(name,afm);
		this.addressBusiness=addressBusiness;
		this.nameRepres=nameRepres;
	}
	
	public void print() {
		System.out.println("Owner>Business "+this.toString());
	}
     

	public String getAddressBusiness() {return addressBusiness;}
	public String getNameRepres() {return nameRepres;}
	
	public void setAddressBusiness(String addressBusiness) {this.addressBusiness = addressBusiness;}
	public void setNameRepres(String nameRepres) {this.nameRepres = nameRepres;}

	
	public String toString() {
		return "Όνομα ιδιοκτήτη :" + getNameOwner() + "\t\tΑΜΦ:" + getAfm() + "\t\tΔιεύθυνση:" + getAddressBusiness()+"\t\tΌνομα εκπροσώπου:" +  getNameRepres();

	}

}
