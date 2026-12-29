package tuc.realty;

import tuc.PropertyTitlesSortedList;

public abstract class Realty {
	
	private int codeRealty;
	private String nomos;
	private String dimos;
	private int area;
	private int worth;
	private float value;
	private PropertyTitlesSortedList pList;
	
	public Realty (int codeRealty,String nomos,String dimos,int area,int worth,float value ) {
		
		this.codeRealty=codeRealty;
		this.nomos=nomos;
		this.dimos=dimos;
		this.area=area;
		this.worth=worth;
		this.value=value;
		this.pList=new PropertyTitlesSortedList();
	}
	

	public int getCodeRealty() {return codeRealty;}
	public String getNomos() {return nomos;}
	public String getDimos() {return dimos;}
	public int getArea() {return area;}
	public int getWorth() {return worth;}
	public float getValue() {return value;}
	public PropertyTitlesSortedList getPList() {return pList;}

	public void setCodeRealty(int codeRealty) {this.codeRealty=codeRealty;}
	public void setNomos(String nomos) {this.nomos=nomos;}
	public void  setDimos(String dimos) {this.dimos=dimos;}
	public void  setArea(int area) {this.area=area;}
	public void  setWorth(int worth) {this.worth=worth;}
	public void  setValue(float value) {this.value=value;}
	

	
    public abstract void print();
	public abstract String toString();

	public abstract int rEnfia();

	

}
