import java.util.Scanner;
  public class BackToSenderLogistics{
    public static void main (String... args){
    Scanner input = new Scanner (System.in);
    
    System.out.print("ENTER YOUR NUMBER OF DELIVERIES: ");
      int numberOfDeliveries = input.nextInt();
    System.out.println("Your wages for the day: " + riderWages (numberOfDeliveries));
    }
      
    
    
    public static int riderWages (int numberOfDeliveries){
    
      int basePay = 5000;
      int totalPay = 0;
      
      if (numberOfDeliveries <= 0 || numberOfDeliveries > 100){
        System.out.println("OUT OF BOUND - NO PAY");
      }
      else if (numberOfDeliveries > 0 && numberOfDeliveries < 50){
        totalPay = numberOfDeliveries * 160 + basePay;
      }
      else if (numberOfDeliveries >= 50 && numberOfDeliveries <= 59){
        totalPay = numberOfDeliveries * 200 + basePay;
      }
      else if (numberOfDeliveries >= 60 && numberOfDeliveries <= 69){
        totalPay = numberOfDeliveries * 250 + basePay;
      }
      else if (numberOfDeliveries >= 70 && numberOfDeliveries <= 100){
        totalPay = numberOfDeliveries * 500 + basePay;
      }
      return totalPay;
    }
  }
  
