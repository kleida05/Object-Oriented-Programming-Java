package tuc;

import list.Item;
import tuc.titles.PropertyTitles;

public class PropertyTitlesItem extends Item{
	
	private PropertyTitles propertyTitles;
	
	public PropertyTitlesItem(PropertyTitles pt) {
		 
		this.propertyTitles=pt;
		
	}
	
	public Object key() {
		return propertyTitles.getNumTitle();

	}

	public boolean equals(Item o) {
		return key().equals(o.key());

	}
	

	public boolean less(Item o) {
		if (((Integer) key()).compareTo((Integer) o.key()) < 0)
			return true;
		return false;

	}
	
	public String toString() {
		return propertyTitles.toString();

	}
	
	public void print() {
		propertyTitles.print();

	}
	
	
	public Object getData(){
		return this.propertyTitles;
	}
}

