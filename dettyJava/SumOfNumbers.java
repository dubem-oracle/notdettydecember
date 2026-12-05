public class SumOfNumbers{
  public static void main (String[] args){
  int sum = 0:
  
  for (int number = 1; number <= 100; number++){
    if (number % 5 == 0){
    sum += number;
    }
  }
  System.out.print("Sum of numbers from 1 - 100 divisible by 5: " + sum);
  }
}
