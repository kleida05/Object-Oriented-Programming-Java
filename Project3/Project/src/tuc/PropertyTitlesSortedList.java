package tuc;

import list.Item;
import list.Node;
import tuc.titles.PropertyTitles;

public class PropertyTitlesSortedList extends EnhancedSortedList{
	
	public void sumAllInHierarchy(){
		Node tmp = head;
		int sum=0;
		while (tmp!=null) {
			Item item = tmp.getValue();
			sum = sum+((PropertyTitles)item.getData()).getRealty().getWorth();
			tmp = tmp.getNext();
		}
		
		
		System.out.println("Συνολική αντικειμενική αξία:"+sum+" ευρώ");
	}

	
  public void enfia() {
	  
			Node tmp = head;
			int sum=0;
			while (tmp!=null) {
				Item item = tmp.getValue();
				sum +=((((PropertyTitles)item.getData()).getRealty().rEnfia())*((((PropertyTitles)item.getData()).getPercent()/100)));
				tmp = tmp.getNext();
			}
			
			
			System.out.println("ΕΝΦΙΑ:"+sum+" ευρώ");
		}
  }

