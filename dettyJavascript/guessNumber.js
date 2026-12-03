const prompt = require ("prompt-sync")();
    
    let secretNumber = 12;
    
    for (let guesser = 0; guesser >= 0; guesser++){
      let number = prompt("GUESS THE SECRET NUMBER: ");
      
        if (number < secretNumber){
          console.log("NUMBER IS TOO LOW");
        }
        if (number > secretNumber){
          console.log("NUMBER IS TOO HIGH");
        }
        else if (number == secretNumber){
          console.log("CONGRATULATIONS!!! NUMBER IS CORRECT");
          System.exit(0);
        }
    }
  }
}
    
