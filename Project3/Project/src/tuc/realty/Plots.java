package tuc.realty;

import list.Item;
import list.Node;
import list.List;
import tuc.titles.PropertyTitles;

public  class Plots extends Realty {
	
	private int maxArea;
	private String typeRealty;
	
	public Plots (int code,String nomos,String dimos,int area,int worth,float value,int maxArea,String typeRealty) {
       super(code,nomos,dimos,area,worth,value);
       
       this.maxArea=maxArea;
       this.typeRealty=typeRealty;
     }
	
	public int getMaxArea() {return maxArea;}
	public String getTypeReatly() {return typeRealty;}
	
	public void setMaxArea(int maxArea) {this.maxArea=maxArea;}
	public void setTypeRealty(String typeRealty) {this.typeRealty=typeRealty;}


	public void print() {
		System.out.println("ΟΙΚΟΠΕΔΑ:  \t\t" + this.toString());
		
	}
	
	public String toString() {
		return "Κωδικός:" + getCodeRealty() + "\t\tΝομός: " + getNomos() + "\t\t\tΔήμος: " + getDimos()+ "\t\tΕμβαδόν: " + getArea()
		+"\t\tΑντικειμενική αξία: " + getWorth()+"\t\tΤιμή ζώνης"+getValue()+ "\t\tΜέγιστο εμβαδόν: " + getMaxArea()+"\t\tΤύπος: " + getTypeReatly();

	}

	public int rEnfia() {
		
		
		return (int) Math.ceil(getValue()*getArea()+0.15*getValue()*getMaxArea());
	}
	
}
	
