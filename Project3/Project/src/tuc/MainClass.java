package tuc;

import java.util.Date;
import tuc.owner.Business;
import tuc.owner.NaturalPerson;
import tuc.owner.Owner;
import tuc.realty.Apartments;
import tuc.realty.Houses;
import tuc.realty.Plots;
import tuc.realty.Realty;
import tuc.titles.PropertyTitles;
import util.StandardInputRead;

public class MainClass {
	
	private RealtySystem realtySystem;
	 
	public RealtySystem getRealtySystem() {
		return realtySystem;
	}
	
	public void setRealtySystem(RealtySystem realtySystem) {
		this.realtySystem=realtySystem;
	}
	
	private StandardInputRead reader;
	private int userOption;
	
	public MainClass() {
		
		realtySystem=new RealtySystem();
		reader = new StandardInputRead();
		userOption=0;
	}
	public static void main(String[] args) {
		
		 MainClass mc=new  MainClass();
		 
		 int userOption = 0;
		 StandardInputRead reader = new StandardInputRead();
		 
		 
		 while (userOption!=11){
			 mc.printMenu();
	         String userInput = reader.readString("Ôé èá Þèåëåò íá êÜíåéò? ");
	         if (userInput == null) {
	                continue;
	            } 
	         else {
	        	 
	        	 
	                try {
	                    userOption = Integer.parseInt(userInput);
	                } 
	                catch (NumberFormatException ex) {
	                    userOption = 0;}   	            	            
	            }
	         
	         switch(userOption) {
	         
	         case 0:
                 continue;
             case 1:	
            	 mc.findRealty();              
                 reader.readString("ÐÜôçóå ïðïéäÞðïôå êïõìðß íá óõíå÷ßóåéò ...");
                 break;
                 
             case 2: 
            	 mc.printRe();
                 reader.readString("ÐÜôçóå ïðïéäÞðïôå êïõìðß íá óõíå÷ßóåéò ...");
                 break;
                 
             case 3: 
            	 mc.printRealtyByCategory();
                 reader.readString("ÐÜôçóå ïðïéäÞðïôå êïõìðß íá óõíå÷ßóåéò ...");
                 break;
                 
             case 4: 
            	 mc.findOwner();
                 reader.readString("ÐÜôçóå ïðïéäÞðïôå êïõìðß íá óõíå÷ßóåéò ...");
                 break;
                 
             case 5:
            	 mc.addNewTitle();
            	 reader.readString("ÐÜôçóå ïðïéäÞðïôå êïõìðß íá óõíå÷ßóåéò ...");
            	 break;
            	 
             case 6:
            	 mc.giveTitleOwner();
            	 mc.giveTitleRealty();
            	 reader.readString("ÐÜôçóå ïðïéäÞðïôå êïõìðß íá óõíå÷ßóåéò ...");
            	 break;
         
             case 7: 
            	 mc. printSum();
                 reader.readString("ÐÜôçóå ïðïéäÞðïôå êïõìðß íá óõíå÷ßóåéò ...");
                 break;
             case 8: 
            	 mc.sumEnfia();
                 reader.readString("ÐÜôçóå ïðïéäÞðïôå êïõìðß íá óõíå÷ßóåéò ...");
                 break;
             case 9: 
            	 mc.addNewRealty();
                 reader.readString("ÐÜôçóå ïðïéäÞðïôå êïõìðß íá óõíå÷ßóåéò ...");
                 break;
                 
             case 10 :  
            	 mc.addNewOwner();
                 reader.readString("ÐÜôçóå ïðïéäÞðïôå êïõìðß íá óõíå÷ßóåéò ...");
                 break;
                 
             case 11: 
             	System.out.println("Åõ÷áñéóôïýìå ðïõ ÷ñçóéìïðïéÞóáôå ôï  MENU...");
                 break;
         
             default:	                    
                 System.out.println("Ç åðéëïãÞ ôïõ ÷ñÞóôç " + userOption + " áãíïÞèçêå...");
                 continue;
	         
	         
	         
	         }
	         }}
	         
	         
	         public void printMenu(){		
	     		System.out.println("----------------------Menu------------------------");
	     		System.out.println("--------------------------------------------------");		
	     		System.out.println("1)ÁÍÁÆÇÔÇÓÇ ÁÊÉÍÇÔÏÕ");
	     		System.out.println("2)ÅÊÔÕÐÙÓÇ ÁÊÉÍÇÔÙÍ");
	     		System.out.println("3)ÁÍÁÆÇÔÇÓÇ ÁÊÉÍÇÔÙÍ ÊÁÔÇÃÏÑÉÁÓ");
	     		System.out.println("4)ÁÍÁÆÇÔÇÓÇ ÉÄÉÏÊÔÇÔÇ");
	     		System.out.println("5)ÍÅÏÓ ÔÉÔËÏÓ ÉÄÉÏÊÔÇÓÉÁÓ");
	     		System.out.println("6)ÅÊÔÕÐÙÓÇ ÔÉÔËÙÍ ÉÄÉÏÊÔÇÓÉÁÓ");
	     		System.out.println("7)ÕÐÏËÏÃÉÓÌÏÓ ÓÕÍÏËÉÊÇÓ ÁÍÔÉÊÅÉÌÅÍÉÊÇÓ ÁÎÉÁÓ ÁÊÉÍÇÔÙÍ");
	     		System.out.println("8)ÕÐÏËÏÃÉÓÌÏÓ ÅÍÖÉÁ");
	     		System.out.println("9)ÅÉÓÁÃÙÃÇ ÁÊÉÍÇÔÏÕ");
	     		System.out.println("10)ÅÉÓÁÃÙÃÇ ÉÄÉÏÊÔÇÔÇ");
	     		System.out.println("11)ÅÎÏÄÏÓ ");
	     	}
	         
	         public void addNewOwner(){
	        	 
	        	 userOption=0;
	     		while(userOption>3 || userOption<1){
	     			System.out.println("===========ÅÉÓÁÃÙÃÇ ÉÄÉÏÊÔÇÔÇ============");		
	     			System.out.println("1) ÖÕÓÉÊÏ ÐÑÏÓÙÐÏ");
	     			System.out.println("2) ÅÐÉ×ÅÉÑÇÓÇ");
	     			System.out.println("3) ÁÊÕÑÙÓÇ");
	     			userOption= reader.readPositiveInt("ÅðÝëåîå:");
	     		}
	     		String name,address,nameRepres;
	     		int key;
	     		Date date;
	     		switch (userOption){		
	     		case 1:
	     			System.out.println("ÅéóÞãáãå ôá äåäïìÝíá:");
	     			name = reader.readString("ÏÍÏÌÁÔÅÐÙÍÕÌÏ :");
	     			key = reader.readPositiveInt("ÁÖÌ :");
	     			address = reader.readString("ÄÉÅÕÈÕÍÓÇ ÊÁÔÏÉÊÉÁÓ :");
	     			date=reader.readDate("ÇÌÅÑÏÌÇÍÉÁ ÃÅÍÍÇÓÇÓ:");
	     			NaturalPerson p = new NaturalPerson(name, key, address,date);
	     			realtySystem.addOwner(p);
	     			System.out.println("Ï éäéïêôÞôçò åéóÞ÷èç!");
	     			break;
	     		case 2:
	     			System.out.println("ÅéóÞãáãå ôá äåäïìÝíá:");
	     			name = reader.readString("ÏÍÏÌÁ :");
	     			key = reader.readPositiveInt("ÁÖÌ :");
	     			address = reader.readString("ÄÉÅÕÈÕÍÓÇ ÅÄÑÁÓ :");
	     			nameRepres = reader.readString("ÏÍÏÌÁÔÅÐÙÍÕÌÏ ÍÏÌÉÌÏÕ ÅÊÐÑÑÏÓÙÐÏÕ:");
	     			Business b = new Business(name, key, address,nameRepres);
	     			realtySystem.addOwner(b);
	     			System.out.println("Ï éäéïêôÞôçò åéóÞ÷èç!");
	     			break;
	     		case 3:
	     			break;			
	     		}
	        	 
	         }
	         
	         
	         public void addNewRealty(){
	        	 userOption=0;
	     		while(userOption>3 || userOption<1){
	     			System.out.println("===========ÅÉÓÁÃÙÃÇ ÁÊÉÍÇÔÏÕ ============");		
	     			System.out.println("1) ÏÉÊÏÐÅÄÁ");
	     			System.out.println("2) ÄÉÁÌÅÑÉÓÌÁÔÁ");
	     			System.out.println("3) ÌÏÍÏÊÁÔÏÉÊÉÅÓ");
	     			System.out.println("4) ÁÊÕÑÙÓÇ");
	     			userOption= reader.readPositiveInt("ÅðÝëåîå:");
	     		}
	     		
	     		String nomos, dimos,type,address,use;
	     		int area,maxArea,maxFloor,numOfPool,floors,numOfRooms,code ,worth;
	     		float value,sp;
	     		Date year;
	     		Realty re;
	     		switch (userOption){		
	     		case 1:
	     			System.out.println("ÅéóÞãáãå ôá äåäïìÝíá:");
	     			code =reader.readPositiveInt("ÊÙÄÉÊÏÓ :");
	     			nomos = reader.readString("ÍÏÌÏÓ:");
	     			dimos = reader.readString("ÄÇÌÏÓ:");
	     			area = reader.readPositiveInt("ÅÌÂÁÄÏÍ:");
	     			worth =  reader.readPositiveInt("ÁÍÔÉÊÅÉÌÅÍÉÊÇ ÁÎÉÁ:");
	     			value=reader.readPositiveFloat("ÔÉÌÇ ÆÙÍÇÓ:");
	     			type = reader.readString("ÔÕÐÏÓ:");
	     		    maxArea=reader.readPositiveInt("ÌÅÃÉÓÔÏ ÏÉÊÏÄÏÌÇÓÉÌÏ ÅÌÂÁÄÏÍ:");	     		    
	     			re= new Plots(code,nomos,dimos,area,worth,value,maxArea,type);
	     			realtySystem.addRealty(re);
	     			System.out.println("Ôï áêßíçôï åéóÞ÷èç!");
	     			break;
	     		case 2:
	     			System.out.println("ÅéóÞãáãå ôá äåäïìÝíá:");
	     			code =reader.readPositiveInt("ÊÙÄÉÊÏÓ :");
	     			nomos = reader.readString("ÍÏÌÏÓ:");
	     			dimos = reader.readString("ÄÇÌÏÓ:");
	     			area = reader.readPositiveInt("ÅÌÂÁÄÏÍ:");
	     			worth = reader.readPositiveInt("ÁÍÔÉÊÅÉÌÅÍÉÊÇ ÁÎÉÁ:");
	     			value=reader.readPositiveFloat("ÔÉÌÇ ÆÙÍÇÓ:");
	     			address = reader.readString("ÄÉÅÕÈÕÍÓÇ:");
	     			year=reader.readDate("ÅÔÏÓ");
	     			use = reader.readString("×ÑÇÓÇ:");
	     			maxFloor= reader.readPositiveInt("ÕØÇËÏÔÅÑÏÓ ÏÑÏÖÏÓ:");
	     			sp= reader.readPositiveFloat("ÓÕÍÔÅËÅÓÔÇÓ ÐÁËÁÉÏÔÇÔÁÓ:");
	     			numOfPool= reader.readPositiveInt("ÁÑÉÈÌÏÓ ÔÅÔÑÁÃÙÍÉÊÙÍ ÌÅÔÑÙÍ ÐÉÓÉÍÁÓ:");
	     			re= new Houses(code,nomos,dimos,area,worth,value,address,year,use,sp,maxFloor,numOfPool);
	     			realtySystem.addRealty(re);
	     			System.out.println("Ôï áêßíçôï åéóÞ÷èç!");
	     			break;
	     		case 3:
	     			System.out.println("ÅéóÞãáãå ôá äåäïìÝíá:");
	     			code =reader.readPositiveInt("ÊÙÄÉÊÏÓ :");
	     			nomos = reader.readString("ÍÏÌÏÓ:");
	     			dimos = reader.readString("ÄÇÌÏÓ:");
	     			area = reader.readPositiveInt("ÅÌÂÁÄÏÍ:");
	     			worth =reader.readPositiveInt("ÁÍÔÉÊÅÉÌÅÍÉÊÇ ÁÎÉÁ:");
	     			value=reader.readPositiveFloat("ÔÉÌÇ ÆÙÍÇÓ:");
	     			address = reader.readString("ÄÉÅÕÈÕÍÓÇ:");
	     			year=reader.readDate("ÅÔÏÓ");
	     			use = reader.readString("×ÑÇÓÇ:");
	     			sp= reader.readPositiveFloat("ÓÕÍÔÅËÅÓÔÇÓ ÐÁËÁÉÏÔÇÔÁÓ:");
	     			floors= reader.readPositiveInt("ÏÑÏÖÏÓ:");
	     			numOfRooms= reader.readPositiveInt("ÁÑÉÈÌÏÓ ÄÙÌÁÔÉÙÍ:");
	     			re= new Apartments(code,nomos,dimos,area,worth,value,address,year,use,sp,floors,numOfRooms);
	     			realtySystem.addRealty(re);
	     			System.out.println("Ôï áêßíçôï åéóÞ÷èç!");
	     			break;
	     		
	     		}		 
	        	 
	        	 
	         }
	         
	         public void addNewTitle(){
	        	 
	        	 PropertyTitles title = null;
	        	 int afm = 0, code = 0,per;	        
	             String type;

	             
	        	 Realty re=realtySystem.searchForRealty(code);
	        	 Owner ow=realtySystem.searchForOwner(afm);
	        	 System.out.println("ÅéóÞãáãå ôá äåäïìÝíá:");
	        	 afm=reader.readPositiveInt("ÁÖÌ ÉÄÉÏÊÔÇÔÇ:");
	        	 code=reader.readPositiveInt("ÊÙÄÉÊÏÓ ÁÊÉÍÇÔÏÕ:");
	        	 per=reader.readPositiveInt("ÐÏÓÏÓÔÏ ÄÉÊÁÉÙÌÁÔÏÓ:");
	        	 type=reader.readString("ÔÕÐÏÓ ÊÕÑÉÏÔÇÔÁÓ:");
	        	re.getPList().insert(new PropertyTitlesItem(title));
	 			ow.getOList().insert(new PropertyTitlesItem(title));
	        
	        	 title=new PropertyTitles(new Date(),re,ow,per,type);
	        	 realtySystem.addTitles(title);
	     		 System.out.println("Ï ôßôëïò åéóÞ÷èç!");

	         }	 
	        	 
	         
	         
	         
	         public void findRealty() {
	        	 
	        	 int key;
	        	 System.out.println("ÅéóÞãáãå ôïí êùäéêü ôïõ áêéíÞôïõ:");
	        	 key= reader.readPositiveInt("ÊÙÄÉÊÏÓ :");
	        	Realty re = realtySystem.searchForRealty(key);
	     		if (re == null){
	     			System.out.println("Ôï áêßíçôï äåí âñÝèçêå! ");
	     		}else{
	     			re.print();
	     		}			
	     	}	

             public void findOwner() {
	        	 
	        	 int key;
	        	 System.out.println("ÅéóÞãáãå ôï ÁÖÌ ôïõ éäéïêôÞôç:");
	        	 key= reader.readPositiveInt("ÁÖÌ :");
	        	Owner re = realtySystem.searchForOwner(key);
	        	 if (re == null){
	     			System.out.println("Ï éäéïêôÞôçò äåí âñÝèçêå!");
	     		}else{
	     			re.print();
	     		}			
	     	}	

             
             public void printRealtyByCategory(){
            	 System.out.println("         ");
            	 System.out.println("Ôé åßäïò áêßíçôá èÝëåéò íá åêôõðþóåéò?");
            	 System.out.println("------Ãéá ïéêüðåäá ãñÜøå Plots-------");
            	 System.out.println("--Ãéá äéáìåñßóìáôá ãñÜøå Apartments--");
            	 System.out.println("-------Ãéá óðßôéá ãñÜøå Houses-------");
         		String category = reader.readString("ÓõìðëÞñùóå ôçí åðéëïãÞ óïõ:");
         		realtySystem.printRealtyByCategory(category);
         	}
         
         	
      
         	public void printRe(){
         		realtySystem.printRealty();
         	}
         	
         	public void giveTitleOwner() {
         		
         		
         		System.out.println("ÅéóÞãáãå ôï ÁÖÌ ôïõ éäéïêôÞôç:");
         		        		
         		int afm=0; 
         		afm = reader.readPositiveInt("ÁÖÌ :");
         		Owner ow=null;
         		ow=realtySystem.searchForOwner(afm);
         		ow.getOList().print();
         		
         	}
         	
         	public void giveTitleRealty() {
         		
         		
         		System.out.println("ÅéóÞãáãå ôïí êùäéêü ôïõ áêéíÞôïõ");
         		       		
         		int code=0; 
         		code= reader.readPositiveInt("ÊÙÄÉÊÏÓ :");
         		Realty re=null;
         		re=realtySystem.searchForRealty(code);
         		re.getPList().print();
         	}
         
         	public void printSum() {
         		int afm=0; 
         		afm = reader.readPositiveInt("ÁÖÌ :");
         		Owner ow=null;
         		ow=realtySystem.searchForOwner(afm);
         		ow.getOList().sumAllInHierarchy();
         		
         	}
         	
         	public void sumEnfia() {
         		int afm=0; 
         		afm = reader.readPositiveInt("ÁÖÌ :");
         		Owner ow=null;
         		ow=realtySystem.searchForOwner(afm);
         		ow.getOList().enfia();
         		
         	}
         	
}
