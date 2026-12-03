const prompt = require ("prompt-sync");
			
    let choice = 0;
    let balance = 1000;

    while (choice != 4){
	    console.log("""
	    ===Welcome to ATM Machine===
	    1. Deposit
	    2. Withdraw
	    3. Check Balance
	    4. Exit
	    Choose an Option: """);
	    
	    choice = Number(prompt("Choose an Option: "));
	    
        switch (choice){
		    case 1: 
		    let depositAmount = Number(prompt("How much do you want to deposit: "));
			    depositAmount = input.nextInt();
			    balance += depositAmount;
			    console.log ("Deposit Successful!!");
			    break;
		    case 2: 
		        let withdrawalAmount = Number(prompt("How much do you want to withdraw:
			    if (withdrawalAmount <= balance){
				    balance -= withdrawalAmount;
				    console.log("Withdrawal Successful");
			    }
			    else{
			        console.log ("Insufficient Balance");
			    }
				break;
		    case 3:	
		        console.log("Your balance: "+ balance + " naira");
			    break;
		    case 4: 
		        console.log("Exiting Application");
			    break;
		    default: 
		        console.log("Invalid Input");
			    break;
	    } 
    }
    }
    }
