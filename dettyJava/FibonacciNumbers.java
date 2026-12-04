  public class FibonacciNumbers{
    public static void main(String[] args){
        int presentNumber = 0;
        int nextNumber = 1;

        while (presentNumber <= 100){
            System.out.println(presentNumber + " ");

           
            nextNumber = presentNumber + nextNumber;
            presentNumber = nextNumber - presentNumber;
        }
    }
}

