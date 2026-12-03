choice = 0
balance = 1000

while (choice != 4):
    print("""
    ===Welcome to ATM Machine===
    1. Deposit
    2. Withdraw
    3. Check Balance
    4. Exit
    Choose an Option: """)
    
    choice = Number(prompt("Choose an Option: "))

    switch (choice)
    case 1: 
        deposit_amount = double(input("How much do you want to deposit: "))
	    balance += deposit_amount
	    print ("Deposit Successful!!")
	    break
    case 2: 
        let withdrawal_amount = double(input("How much do you want to withdraw: "))
	    if withdrawal_amount <= balance:
		    balance -= withdrawal_amount
		    print("Withdrawal Successful")
	    
	    else:
	        print ("Insufficient Balance")
	    
		break
    case 3:	
        print("Your balance: "+ balance + " naira"):
	    break
    case 4:
        print("Exiting Application")
	    break
    default: 
        print("Invalid Input")
	    break
 
