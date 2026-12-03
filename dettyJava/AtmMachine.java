import java.util.Scanner;
	public class AtmMachine{
		public static void main (String [] args){
		
			Scanner input = new Scanner (System.in);
			
			int choice = 0;
			int balance = 1000;
			
			while (choice != 4){
				System.out.println("""
				===Welcome to ATM Machine===
				1. Deposit
				2. Withdraw
				3. Check Balance
				4. Exit
				Choose an Option: """);
				choice = input.nextInt();
				switch (choice){
					case 1: 
					  System.out.println("How much do you want to deposit: ");
						int depositAmount = input.nextInt();
						balance += depositAmount;
						System.out.println("Deposit Successful!!");
						  break;
					case 2: 
					  System.out.println("How much do you want to withdraw: ");
						int withdrawalAmount = input.nextInt();
						if (withdrawalAmount <= balance){
							balance -= withdrawalAmount;
							System.out.println("Withdrawal Successful");
						}
						else{
						      System.out.println("Insufficient Balance");
						}
							break;
					case 3:	
					  System.out.println("Your balance: "+ balance + " naira");
						break;
					case 4: 
					  System.out.println("Exiting Application");
						break;
					default: System.out.println("Invalid Input");
						break;
				} 
			}
		}
	}
