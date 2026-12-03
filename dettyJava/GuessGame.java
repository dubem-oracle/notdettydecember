import java.util.Scanner;
public class GuessGame{
  public static void main (String... args){
  
    Scanner input = new Scanner(System.in);
    
    int secretNumber = 12;
    
    for int guesser = 0; guesser >= 0; guesser++:
      System.out.print("GUESS THE SECRET NUMBER: ");
      int number = input.nextInt();
        if (number < secretNumber){
          System.out.println("NUMBER IS TOO LOW");
        }
        if (number > secretNumber){
          System.out.println("NUMBER IS TOO HIGH");
        }
        else if (number == secretNumber){
          System.out.println("CONGRATULATIONS!!! NUMBER IS CORRECT");
          System.exit(0);
        }
    }
  }
}
    
