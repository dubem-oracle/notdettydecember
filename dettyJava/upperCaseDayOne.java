//BREAKFAST
import java.util.Scanner;
  public class upperCaseDayOne{
    public static void main (String[] args){
      Scanner input = new Scanner (System.in);
      System.out.print("ENTER ANY WORDS OF YOUR CHOICE: ");
      String userInput = input.nextLine();
      System.out.println("The converted word to UPPERCASE: " + upperCase(userInput));

    }


  public static String upperCase(String name){
    return name.toUpperCase();
    
  }

   
  
  
  
}
