
package tuc.realty;

import java.util.Date;
import list.List;
import list.Item;
import list.Node;
import tuc.titles.PropertyTitles;

public class Apartments extends Buildings{
	
  private int floors;
  private int numOfRooms ;
	
  public Apartments(int code, String nomos, String dimos, int area, int worth, float value, String  addressBuild,Date  yearBuild,String use,double sp,int floors,int numOfRooms) {
	  super(code,nomos,dimos,area,worth,value,addressBuild, yearBuild,use,sp);
	  this.floors=floors;
	  this.numOfRooms=numOfRooms;
  }
  public void print() {
		System.out.println("ΔΙΑΜΕΡΙΣΜΑΤΑ:       " + this.toString());
  }	

  public int getFloors() {return floors;}
  public int getNumOfRooms() {return numOfRooms;}
  
  public void  setFloors(int floors) {this.floors=floors;}
  public void  setNumOfRooms(int numOfRooms) {this.numOfRooms=numOfRooms;}
  
  public String toString() {
		return super.toString() + "\t\tΌροφοι: " + getFloors()+ "\t\tΑριθμός δωματίων: " + getNumOfRooms();		
	}
  public int rEnfia(){
	  return (int) Math.ceil(getValue()*getArea()*getSp()*(1+getFloors()*0.05 ));
  }
  }
