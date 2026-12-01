import java.util.Scanner;
public class Asterisks{
  public static void main (String[] args){
  
  Scanner input = new Scanner (System.in); 
  String star = "";
  for (int index = 0; index >= 0; index++){
    System.out.print ("ENTER ONLY NUMBERS BETWEEN 1 AND 15(ENTER 22 TO STOP): ");
    int number = input.nextInt();
    
    if (number <= 1 || number >= 15){
      System.out.println("INVALID NUMBER");
    }
    if (number == 22){
      break;
    } 
    if (number > 1 && number < 15){
      for (int asterisks = 1; asterisks <= number; asterisks++){
      star += "*";
      }
    }
    star += "\n";
  }
  
  System.out.print(star);
  
  }
}
    
