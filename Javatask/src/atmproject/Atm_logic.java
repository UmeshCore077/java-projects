package atmproject;

public class Atm_logic implements ATM {
		
		private Atm_pojo account;
		
		public Atm_logic(Atm_pojo account) {
			this.account=account;
		}
		
		@Override
		public void checkbalance(String pin) {
			// TODO Auto-generated method stub
			if(!account.getPin().equals(pin)) {
				System.out.println("Incorrect pin");
				return;	
			}
			System.out.println("Available balance" +account.getBalance());	
		}

		@Override
		public void withdraw(double amount,String pin) {
			// TODO Auto-generated method stub
			if(!account.getPin().equals(pin)) {
				System.out.println("Incorrect pin");
				return;	
			}
			if(amount<=0) {
				System.out.println("Enter valid amount");
				return;
			}
			if(amount>account.getBalance()) {
				System.out.println("Insufficient Balance");
				return;
			}
			account.setBalance(account.getBalance()-amount);
			System.out.println("Successful withdraw");
			
			
		}

		@Override
		public void deposit(double amount,String pin) {
			// TODO Auto-generated method stub
			if(!account.getPin().equals(pin)) {
				System.out.println("Incorrect pin");
				return;	
			}
			if(amount<=0) {
				System.out.println("Enter valid amount");
				return;
			}
			account.setBalance(account.getBalance()+amount);
			System.out.println("Deposit successfully");
			
			
		}
		@Override
		public void changepin(String oldpin, String newpin) {
			// TODO Auto-generated method stub
			if(!account.getPin().equals(oldpin)) {
				System.out.println("Incorrect pin");
				return;	
			}
			account.setPin(newpin);
			System.out.println("Pin change Successfully");
			
		}

		
		
		
}


