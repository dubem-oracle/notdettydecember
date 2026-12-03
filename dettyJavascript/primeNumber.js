const prompt = require ("prompt-sync")();
    
    let number = prompt ("ENTER A NUMBER: ");
    let primeCounter = 0;
    
    if (number > 1){
      for (let counter = 1; counter <= number; counter++){
        if(number % counter == 0){
          primeCounter++;
        }
      }
        if (primeCounter == 2){
          System.out.println(number + " is a prime number");
        }
        else{
          console.log(number + " is not a prime number");
          console.log(number + " is not a prime number");
        }      
    }
    
        for (let counter = 1; counter <= number; counter++){
		primeCounter = 0;
		for (let factor = 1; factor<= counter; factor++){
			if(counter%factor == 0){
			primeCounter++;
			}
			
		}
		if (primeCounter == 2){
			console.log(counter);
		}
		}
		}
		else{
			console.log("It is not a prime number");
		}
    

        
        
        
        
        
        
        
        
        
        
        
