package tuc.realty;

import java.util.Date;

public abstract class Buildings extends Realty{
	private String  addressBuild;
	private Date   yearBuild;
	private String use;
	private double sp;
	
	public Buildings(int code, String nomos, String dimos, int area, int worth, float value, String  addressBuild,Date yearBuild,String use,double sp) {
		super(code,nomos,dimos,area,worth,value);
		this.addressBuild=addressBuild;
		this.yearBuild=yearBuild;
		this.use=use;
		this.sp=sp;
	}
	
	
	public String getAddressBuild() {return addressBuild;}
	public Date getYearBuild() {return yearBuild;}
	public String getUse() {return use;}
	public double getSp() {return sp;}
	
	public void setAddressBuild(String addressBuild) {this.addressBuild=addressBuild;}
	public void setYearBuild(Date yearBuild) {this.yearBuild=yearBuild;}
	public void setUse(String use) {this.use=use;}
	
	public String toString() {
		return "Κωδικός:" + getCodeRealty() + "\t\tΝομός: " + getNomos() + "\t\t\tΔήμος: " + getDimos()+ "\t\tΕμβαδόν: " + getArea()
	  +"\t\tΑντικειμενική αξία: " + getWorth()+"\t\tΤιμή ζώνης"+getValue()+ "\t\tΔιεύθυνση: " + getAddressBuild()+"\t\tΈτος κατασκεύης: " + getYearBuild()+"\t\tΧρήση: " + getUse();

	}

	
}
