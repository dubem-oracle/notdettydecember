const prompt = require ("prompt-sync")();

  let star = "";
  for (let index = 0; index >= 0; index++){
    let number = prompt ("ENTER ONLY NUMBERS BETWEEN 1 AND 15(ENTER 22 TO STOP): ");
    
    if (number <= 1 || number >= 15){
      console.log("INVALID NUMBER");
    }
    if (number == 22){
      break;
    } 
    if (number > 1 && number < 15){
      for (let asterisks = 1; asterisks <= number; asterisks++){
      star += "*";
      }
    }
    star += "\n";
  }
  
  console.log(star);
  
      
