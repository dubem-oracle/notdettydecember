import java.util.Scanner;
public class PrimeNumber{
  public static void main (String... args){
  
    Scanner input = new Scanner(System.in);
    
    System.out.print("ENTER A NUMBER: ");
    int number = input.nextInt();
    int primeCounter = 0;
    if (number > 1){
      for (int counter = 1; counter <= number; counter++){
        if(number % counter == 0){
          primeCounter++;
        }
      }
        if(primeCounter == 2){
          System.out.println(number + " is a prime number");
        }
        else{
          System.out.println(number + " is not a prime number");
          System.out.println(number + " is not a prime number");
      }      
    }
    
        for (int counter = 1; counter <= number; counter++){
		primeCounter = 0;
		for (int factor = 1; factor<= counter; factor++){
			if(counter%factor == 0){
			primeCounter++;
			}
			
		}
		if (primeCounter == 2){
			System.out.println(counter);
		}
		}
		}
		else{
			System.out.println("It is not a prime number");
		}
    
  }
}
        
        
        
        
        
        
        
        
        
        
        
