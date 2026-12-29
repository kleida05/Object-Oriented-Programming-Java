package tuc;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import tuc.owner.Business;
import tuc.owner.NaturalPerson;
import tuc.owner.Owner;
import tuc.realty.Apartments;
import tuc.realty.Houses;
import tuc.realty.Plots;
import tuc.realty.Realty;
import tuc.titles.PropertyTitles;


public class RealtySystem {
	
	private String nameSystem;
	private String url;
    private EnhancedSortedList owners;
    private EnhancedSortedList realÅstate;
    private PropertyTitlesSortedList titles;
    SimpleDateFormat d= new  SimpleDateFormat("yyyy/mm/dd");
    SimpleDateFormat y= new  SimpleDateFormat("yyyy");
   
   
     public RealtySystem() {	
    		 
    	nameSystem="Movable property management"; 
    	url="http://www.movable property management.com";
    	owners=new EnhancedSortedList();
    	realÅstate=new EnhancedSortedList();
    	titles=new PropertyTitlesSortedList();
    	 
        NaturalPerson n1 = null;
		try {
			n1 = new NaturalPerson ("Íéêüëáïò ÁñáìğáôæŞò" ,123456789,"Ğáğáöëİóóá 2",d.parse("1978/05/12"));
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        NaturalPerson n2 = null;
		try {
			n2 = new NaturalPerson("Ãåşñãéïò Ìé÷áŞë" ,987456321,"ÌÜíïõ 10",d.parse("1985/01/15" ));
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        NaturalPerson n3 = null;
		try {
			n3 = new NaturalPerson("ÉïêÜóôç ÌÜíïõ" ,741258963,"ÊôéóôÜêç 1",d.parse("1970/11/13"));
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        NaturalPerson n4 = null;
		try {
			n4 = new NaturalPerson("¢ííá ÊáôñÜêç" ,236716384,"Ôóü÷á",d.parse("1990/07/28"));
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        
        Business b1=new Business("Informix" ,341345657,"Ğáğáíáóôáóßïõ 10","Åëİíç ÄŞìïõ");
        Business b2=new Business("SuperFood" ,423451241,"Óïıôóïõ 20","Ìáñßá ĞáğğÜ");
        		
        Plots p1=new Plots(1000020010,"ÁôéêŞò","Áèçíáßùí",800,180000,(float) 0.5,600,"ÏÉÊÏÄÏÌÇÓÉÌÏ");
        Plots p2=new Plots(1000020011,"×áíßùí","×áíßùí",700,1100000,(float)0.5,400,"ÏÉÊÏÄÏÌÇÓÉÌÏ");
        Plots p3=new Plots(1000020012,"×áíßùí","Áêñùôçñßïõ",1100,500000,(float)0.4,0,"ÁÃÑÏÔÅÌÁ×ÉÏ");
        
        Apartments a1 = null;
		try {
			a1 = new Apartments(1000030030,"Ñåèıìíïõ","Ñåèıìíïõ",90,170000,(float)2.0,"Êïõíôïõñéşôïõ 3",y.parse ("1977"),"ÊÁÔÏÉÊÉÁ",0.5,2,4);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        Apartments a2 = null;
		try {
			a2 = new Apartments(1000030031,"ÁôéêŞò","Áèçíáßùí",105,180000,(float)2.5,"Ğáíüñìïõ 20",y.parse("2015"),"ÊÁÔÏÉÊÉÁ",1.0,4,5);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        Apartments a3 = null;
		try {
			a3 = new Apartments(1000030032,"Çñáêëåßïõ","Çñáêëåßïõ",150,250000,(float)1.5,"Êíùóóïı 12",y.parse("1990"),"ÅĞÁÃÃÅËÌÁÔÉÊÇ ÓÔÅÃÇ",0.8,0,6);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        
        Houses h1 = null;
		try {
			h1 = new Houses(1000040040,"Ëáóéèßïõ","Óçôåßáò",80,100000,(float)1.7,"4çò Óåğôåìâñßïõ",y.parse ("1991"),"ÊÁÔÏÉÊÉÁ",0.8,1,0);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        Houses h2 = null;
		try {
			h2 = new Houses(1000040041,"×áíßùí","×áíßùí",600,500000,(float)1.5,"ĞñïöŞôç Çëßá 13",y.parse ("2017"),"ÊÁÔÏÉÊÉÁ",1.0,2,100);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}	
        Houses h3 = null;
		try {
			h3 = new Houses(1000040042,"ÁôéêŞò","×áëáíäñßïõ",200,300000,(float)1.0,"Áãßïõ Ãåùñãéïõ",y.parse ("1980"),"ÅĞÁÃÃÅËÌÁÔÉÊÇ ÓÔÅÃÇ",0.5,1,0);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        
        PropertyTitles t1 = null;
		try {
			t1 = new PropertyTitles(d.parse ("2000/05/12") ,p1,n1,50,"ĞËÇÑÇÓ");
			p1.getPList().insert(new PropertyTitlesItem(t1));
			n1.getOList().insert(new PropertyTitlesItem(t1));
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
        PropertyTitles t2 = null;
		try {
			t2 = new PropertyTitles(d.parse ("2000/05/12") ,p1,n2,50,"ĞËÇÑÇÓ");
			p1.getPList().insert(new PropertyTitlesItem(t2));
			n2.getOList().insert(new PropertyTitlesItem(t2));
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        PropertyTitles t3 = null;
		try {
			t3 = new PropertyTitles(d.parse ("2001/06/01") ,p2,n1,100,"ĞËÇÑÇÓ");
			p2.getPList().insert(new PropertyTitlesItem(t3));
			n1.getOList().insert(new PropertyTitlesItem(t3));
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        PropertyTitles t4 = null;
		try {
			t4 = new PropertyTitles(d.parse ("2003/09/20") ,p3,n3,100,"ĞËÇÑÇÓ");
			p3.getPList().insert(new PropertyTitlesItem(t4));
			n3.getOList().insert(new PropertyTitlesItem(t4));
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        PropertyTitles t5 = null;
		try {
			t5 = new PropertyTitles(d.parse ("2010/11/24") ,a1,n4,100,"ĞËÇÑÇÓ");
			a1.getPList().insert(new PropertyTitlesItem(t5));
			n4.getOList().insert(new PropertyTitlesItem(t5));
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        PropertyTitles t6 = null;
		try {
			t6 = new PropertyTitles(d.parse ("2013/08/26") ,a2,n4,100,"ØÉËÇ");
			a2.getPList().insert(new PropertyTitlesItem(t6));
			n4.getOList().insert(new PropertyTitlesItem(t6));
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        PropertyTitles t7 = null;
		try {
			t7 = new PropertyTitles(d.parse ("2017/04/02") ,a3,b2,100,"ĞËÇÑÇÓ");
			a3.getPList().insert(new PropertyTitlesItem(t7));
			b2.getOList().insert(new PropertyTitlesItem(t7));
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        PropertyTitles t8 = null;
		try {
			t8 = new PropertyTitles(d.parse ("2016/07/03") ,h1,n3,100,"ĞËÇÑÇÓ");
			h1.getPList().insert(new PropertyTitlesItem(t8));
			n3.getOList().insert(new PropertyTitlesItem(t8));
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        PropertyTitles t9 = null;
		try {
			t9 = new PropertyTitles(d.parse ("2005/03/13") ,h2,n3,100,"ÅĞÉÊÁÑĞÉÁ");
			h2.getPList().insert(new PropertyTitlesItem(t9));
			n3.getOList().insert(new PropertyTitlesItem(t9));
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        PropertyTitles t10 = null;
		try {
			t10 = new PropertyTitles(d.parse ("2016/07/03") ,h3,b1,100,"ĞËÇÑÇÓ");
			h3.getPList().insert(new PropertyTitlesItem(t10));
			b1.getOList().insert(new PropertyTitlesItem(t10));
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        
    	
    	
    	owners.insert(new OwnerItem(n1));
    	owners.insert(new OwnerItem(n2));
    	owners.insert(new OwnerItem(n3));
    	owners.insert(new OwnerItem(n4));
    	owners.insert(new OwnerItem(b1));
    	owners.insert(new OwnerItem(b2));

    	realÅstate.insert(new RealtyItem(p1));
    	realÅstate.insert(new RealtyItem(p2));
    	realÅstate.insert(new RealtyItem(p3));
    	realÅstate.insert(new RealtyItem(a1));
    	realÅstate.insert(new RealtyItem(a2));
    	realÅstate.insert(new RealtyItem(a3));
    	realÅstate.insert(new RealtyItem(h1));
    	realÅstate.insert(new RealtyItem(h2));
    	realÅstate.insert(new RealtyItem(h3));

    	titles.insert(new PropertyTitlesItem(t1));
    	titles.insert(new PropertyTitlesItem(t2));
    	titles.insert(new PropertyTitlesItem(t3));
    	titles.insert(new PropertyTitlesItem(t4));
    	titles.insert(new PropertyTitlesItem(t5));
    	titles.insert(new PropertyTitlesItem(t6));
    	titles.insert(new PropertyTitlesItem(t7));
    	titles.insert(new PropertyTitlesItem(t8));
    	titles.insert(new PropertyTitlesItem(t9));
    	titles.insert(new PropertyTitlesItem(t10));
    }
	
	
	public void setNameSystem(String ns) {
		
		nameSystem=ns;
	}
	
    public void setUrl(String u) {
		
		url=u;
	}
    
    
    public void print() {
    	
		System.out.println("----------------ÄÉÁ×ÅÉÑÇÓÇ ÁÊÉÍÇÔÇÓ ĞÅÑÉÏÕÓÉÁÓ------------------");				
		System.out.println(nameSystem);
		System.out.println("--------------------------ÉÄÉÏÊÔÇÔÅÓ----------------------------");		
		owners.print();
		System.out.println("---------------------------ÁÊÉÍÇÔÁ------------------------------");
		realÅstate.print();
		System.out.println("----------------------ÔÉÔËÏÉ ÉÄÏÊÔÇÓÉÁÓ-------------------------");
		titles.print();
		
	}
     
  
    public void addOwner(Owner ow){		
    	owners.insert(new OwnerItem(ow));
	}


	public void addRealty (Realty re) {
		realÅstate.insert(new RealtyItem(re));		
	}
	

	public void addTitles (PropertyTitles pt) {
		titles.insert(new PropertyTitlesItem(pt));		
	}
    
	
	public Realty searchForRealty(int serial){
		RealtyItem aItem = (RealtyItem)realÅstate.search( serial);
		if (aItem!=null){		
			return (Realty)aItem.getData();
		}else{
			return null;
		}
	}
	

	public void printRealtyByCategory(String reClass){
		realÅstate.printAllInHierarchy(reClass);
	}
	
	public Owner searchForOwner(int afm){
		OwnerItem ïItem = (OwnerItem)owners.search(afm);
		if (ïItem==null){
			return null;
		}else{
			return (Owner)ïItem.getData();
		}
	}
	
	

	public PropertyTitlesSortedList getTitles() {
		return titles;
	}
	
	public void setTtles(PropertyTitlesSortedList titles) {
		this.titles = titles;
	}	
	
	public void printRealty () {
		realÅstate.print();		
	}
	

	

	}
