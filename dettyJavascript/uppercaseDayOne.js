//BREAKFAST
const prompt = require("prompt-sync")();
      let userInput = prompt ("ENTER YOUR CHOICE OF WORDS: ");
      console.log("The converted word to uppercase: " + uppercase(userInput));
      
      
function uppercase(userInput){
    converterCase = "";
    lowerCase = ['a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z']
    upperCase = ['A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z']
    
    for (letter of userInput){
        for (index = 0; index < lowerCase.length; index++){
            if (letter == lowerCase[index]){
                converterCase += upperCase[index];
                break;
            }
            if (index == lowerCase.length -1){
                converterCase += letter;
            }
        }
    }
                
                
    return converterCase;
}

