package recipe;

import java.util.Vector;
import java.util.Date;

public class MainClass {

	public static void main(String[] args) {
		
		
		MedicineSystem Phar= new  MedicineSystem("Pharmacy","http://www.pharmacy.com");
		
		
		Phar.addMedicine(new Medicine("VILIMEN F.C.TAB 10MG/TAB BTx30", 8.6, "66705"));
		Phar.addMedicine(new Medicine("VILIMEN F.C.TAB 20MG/TAB BTx28",3.50,"77646"));
 		Phar.addMedicine(new Medicine("SILODOSIN/RONTIS CAPS 4MG/CAP", 7.40 ,"91091"));
		Phar.addMedicine(new Medicine("SILODOSIN/RONTIS CAPS 8MG/CAP",6.00,"83355"));
		Phar.addMedicine(new Medicine("DINAPLEX CAPS (0.5+0.4)MG/CAP",2.20,"61654"));
		Phar.addMedicine(new Medicine("FLUCANID CAPS 100MG/CAP",2.80, "27156"));
		Phar.addMedicine(new Medicine("FLUCANID CAPS 200MG/CAP",12.00,"94464"));
		Phar.addMedicine(new Medicine("FLUSENIL CAPS 150MG/CAP",15.00 ,"49907"));
		Phar.addMedicine(new Medicine("NORBAL TAB 10MG/TAB",11.47,"94763"));
		Phar.addMedicine(new Medicine("ZORTAL F.C.TAB 100MG/TAB",3.55,"73286"));
		Phar.addMedicine(new Medicine("ZORTAL F.C.TAB 50MG/TAB", 5.80,"99555"));
		Phar.addMedicine(new Medicine("DORALIN F.C.TAB 40MG/TAB", 6.90, "88825"));
		
		
		Phar.addDoctor(new Doctor (" жаидым дглосхемгс","саяайгмос","пахокоцос","7718"));
		Phar.addDoctor(new Doctor (" аийатеяимг","тсеккоу","ояхопедийос","3644"));
		Phar.addDoctor(new Doctor (" тфамгс","жытайгс","ояхопедийос","8391"));
		Phar.addDoctor(new Doctor ("цеыяциос","вафкгс","межяокоцос","9456"));
		Phar.addDoctor(new Doctor (" иасым","вяусолаккгс","йаядиокоцос","2193"));
		Phar.addDoctor(new Doctor ("йымстамтимос","алпатфидгс","йаядиокоцос","3336"));
		Phar.addDoctor(new Doctor ("сытгягс","амдяеоу","ьувиатяос","4918"));
		Phar.addDoctor(new Doctor ("лаяиа","аяцуяиоу","ьувиатяос","8775"));
		Phar.addDoctor(new Doctor ("апостокос мийокаос","базкайгс","ояхопедийос","8909"));
		Phar.addDoctor(new Doctor ("сожойкгс жикаяетос","цабяигкидгс","пмеуломокоцос","8843"));
		Phar.addDoctor(new Doctor (" йымстамтимос ояестгс","циаммайопоукос","акеяциокоцос","9089"));
		Phar.addDoctor(new Doctor ("хеодыяа","хеодыяопоукоу","пахокоцос","3669"));


		Phar.addInsured(new Insured("цеыяциа","жяацйисйатоу","1965654655"));
		Phar.addInsured(new Insured("басикийг","мийгтопоукоу","1974020145"));
		Phar.addInsured(new Insured("лаяиа","амдяиопоукоу","1982014567"));
		Phar.addInsured(new Insured("диомусиа","памацайг" ,"1982014567"));
		Phar.addInsured(new Insured("еутеяпг","йуяламидоу","2017335604"));
		Phar.addInsured(new Insured("бийтыяиа","тфоуяа","1976059123"));
		Phar.addInsured(new Insured(" жяатфесйа","мтоуяоу","1994328235"));
		Phar.addInsured(new Insured("екемг","тсайакидоу","1999378431"));
		Phar.addInsured(new Insured("йымстамтима","аццекопоукоу","2013369307"));
		Phar.addInsured(new Insured("екемг","цяабамг","1973427485"));
		Phar.addInsured(new Insured("амтиопг","лоуфопоукоу","2015360809"));
		Phar.addInsured(new Insured("хеодыяа","хеодыяопоукоу","2002388680"));
		
	}
	public void printMainMenu() 
		// Greetings
		System.out.println("\n\nWelcome to TUC Pharmacy v1.0\n");
		
		// Actual Menu
		System.out.println("Main Menu");
		System.out.println("\1) Insert Medicine");
		System.out.println("\2) Insert Doctor");
		System.out.println("\3) Insert Patient");
		System.out.println("\4) Insert Prescription");
		System.out.println("\5) Delete Patient");
		System.out.println("\6) Find Prescription data ,Doctors, Patients, Medicines");
		System.out.println("\7) Print all Doctors, Patients, Medicines or Prescriptions");
		 	
		
		 //den kalesa tis methods
		 

	}
	


}










