
package tuc;

import list.Item;
import list.Node;
import list.SortedList;
import tuc.titles.PropertyTitles;

public class EnhancedSortedList extends SortedList{
	public EnhancedSortedList() {
		super();
	}

	public Item search(int key){
		Node tmpNode = head;
		while (tmpNode != null){
			if (tmpNode.getValue().key().equals(new Integer(key))){
				return tmpNode.getValue();
			}
			tmpNode = tmpNode.getNext();
		}
		return null;
	}
	
	public void printAllInHierarchy(String className){
		Node tmp = head;
		try{
			while (tmp!=null){
				Item item = tmp.getValue();				
				if (Class.forName("tuc.realty."+className).isInstance(item.getData())){
					item.print();
				}
				tmp = tmp.getNext();
			}
		}catch (ClassNotFoundException ex){
			System.out.println("Αυτή η κλάση  "+className+" δεν υπάρχει...");
		}		
	}
	
    
	
}

