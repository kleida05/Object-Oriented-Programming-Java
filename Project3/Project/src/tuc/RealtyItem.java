package tuc;

import list.Item;
import tuc.realty.Realty;

public class RealtyItem extends Item{
	
	private Realty realty;
	
	public RealtyItem(Realty ir) {
		this.realty=ir;
	}

	public Object key() {
		return realty.getCodeRealty();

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
		return realty.toString();

	}
	public void print() {
		realty.print();

	}
	
	public Object getData(){
		return this.realty;
	}
}
