package tuc.realty;

import java.util.Date;

import list.Item;
import list.Node;
import tuc.titles.PropertyTitles;

public class Houses extends Buildings {
   
	private int maxFloor;
	private int numPool;
	
	public Houses(int codeRealty, String nomos, String dimos, int area, int worth, float value, String  addressBuild,Date  yearBuild,String use,double sp,int maxFloor,int numOfPool) {
		  super(codeRealty,nomos,dimos,area,worth,value,addressBuild, yearBuild,use,sp);
		  this.maxFloor=maxFloor;
		  this.numPool=numOfPool;
	  }
	  public void print() {
			System.out.println("ΣΠΙΤΙΑ: \t\t" + this.toString());
	  }	

	  public int getMaxFloors() {return maxFloor;}
	  public int getNumOfPool() {return numPool;}
	  
	  public void  setMaxFloors(int maxFloor) { this.maxFloor=maxFloor;}
	  public void  setNumOfPool(int numOfPools) {this.numPool=numOfPools;}
	  
	  public String toString() {
			return super.toString() + "\t\tΜέγιστος όροφος: " + getMaxFloors()+ "\t\tΑριθμός. τ.μ πισίνας: " + getNumOfPool();		
		}

	  public int rEnfia() {
		  return (int) Math.ceil(getValue()*getArea()*getSp()+getNumOfPool()*10);

	}

}
