package tuc.titles;

import java.util.Date;
import java.util.Random;
import tuc.owner.Owner;
import tuc.realty.Realty;


  public class PropertyTitles {
	
	private int numTitle;
	private Date  dateTitle;
	private Realty realty;
	private Owner owner;
	private int percent;
	private String typeTitle;
	Random rand=new Random();
	
	public  PropertyTitles() {
		
		this.numTitle=rand.nextInt(200);
	}
	
	public  PropertyTitles(Date  dateTitle,Realty realty,Owner owner,int percent,String typeTitle) {
		
		this.dateTitle=dateTitle;
		this.realty=realty;
		this.owner=owner;
		this.percent=percent;
		this.typeTitle=typeTitle;
		this.numTitle=rand.nextInt(200);	
	}

	
	public int getNumTitle() {return numTitle;}
	public Date getDateTitle() {return dateTitle;}
	public Realty getRealty() {return realty;}
	public Owner getOwner() {return owner;}
	public int getPercent() {return percent;}
	public String getTypeTitle() {return typeTitle;}
	
	public void setNumTitle(int numTitle) {this.numTitle = numTitle;}
	public void setDateTitle(Date dateTitle) {this.dateTitle =dateTitle;}
	public void setRealty(Realty realty) {this.realty = realty;}
	public void setOwner(Owner owner) {this.owner = owner;}
	public void setPercent(int  percent) {this.percent = percent;}
	public void setTypeTitle(String typeTitle) {this.typeTitle =typeTitle;}


	public void print() {
		System.out.println("\tΜοναδικός αριθμός τίτλου:"+getNumTitle()+"\t\tΗμερομηνία απόκτησης του τίτλου: "+getDateTitle()+"\t\tΑκίνητο που αφορά:"+getRealty()
		+"\t\tΤον Ιδιοκτήτη: "+getOwner()+"\t\tΤο ποσοστό δικαιώματος στο ακίνητο:"+getPercent()+"\t\tΤον τύπο κυριότητας [ΠΛΗΡΗΣ, ΨΙΛΗ , ΕΠΙΚΑΡΠΙΑ] : "+getTypeTitle());	
	}
	
	
	
	public String toString() {
		
		return "\tΜοναδικός αριθμός τίτλου:"+getNumTitle()+"\t\tΗμερομηνία απόκτησης του τίτλου: "+getDateTitle()+"\t\tΑκίνητο που αφορά:\t\t"  +getRealty()
		+"\t\tΤον Ιδιοκτήτη:"+getOwner()+"\t\tΤο ποσοστό δικαιώματος στο ακίνητο:"+getPercent()+"\t\tΤον τύπο κυριότητας [ΠΛΗΡΗΣ, ΨΙΛΗ , ΕΠΙΚΑΡΠΙΑ]  :"+getTypeTitle() ;

	}
	
	
	
}
