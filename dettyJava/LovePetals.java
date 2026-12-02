import java.util.Scanner;
  public class LovePetals{
    public static void main (String... args){
    
      Scanner input = new Scanner (System.in);
      
      System.out.print("ENTER THE NUMBER OF PETALS: ");
      int firstPetals = input.nextInt();
      System.out.print("ENTER THE NUMBER OF PETALS: ");
      int secondPetals = input.nextInt();
      
      System.out.println("THEY ARE IN LOVE: " + LovePetals(firstPetals, secondPetals));
    }
      
      
      
      public static boolean LovePetals(int firstPetals, int secondPetals){
      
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
  }   
      
      
      
