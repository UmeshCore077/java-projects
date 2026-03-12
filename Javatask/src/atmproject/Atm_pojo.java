package atmproject;
public class Atm_pojo {
	private String name;
	private String accno;
	private String pin;
	private double balance;
	public Atm_pojo(String name,String accno,String pin,double balance) {
		this.name=name;
		this.accno=accno;
		this.pin=pin;
		this.balance=balance;
	}
	public void setPin(String pin) {
		this.pin=pin;
	}	
	public String getName() {
		return name;	
	}
	public void setBalance(double balance) {
		this.balance=balance;
	}
    public String getAccno() {
    	     return accno;
    }
    public String getPin() {
    	     return pin;
    }
    public double getBalance() {
    	return balance;
    }
}
