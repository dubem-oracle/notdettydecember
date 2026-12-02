const prompt = require ("prompt-sync")();

  let firstPetals = prompt ("ENTER THE NUMBER OF PETALS: ");
  let secondPetals = prompt ("ENTER THE NUMBER OF PETALS: ");
  
  console.log("THEY ARE IN LOVE: " + LovePetals(firstPetals, secondPetals));

  
  
    function LovePetals(firstPetals, secondPetals){
  
        if (firstPetals % 2 == 0 && secondPetals % 2 != 0){
         return true;
        }
        if (secondPetals % 2 == 0 && firstPetals % 2 != 0){
          return true;
        }
        else{
          return false;
        }
    }

  
   
  
  
      
