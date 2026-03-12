package atmproject;

public interface ATM {
	void checkbalance(String pin);
    void withdraw(double amount,String pin);
    void deposit(double amount,String pin);
    void changepin(String oldpin,String newpin);
 
}
