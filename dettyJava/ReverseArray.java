import java.util.Arrays;
public class ReverseArray{
    public static void main(String[] args){
        int[] numbers = {10, 20, 30, 40, 50};

        int leftSide = 0;
        int rightSide = numbers.length - 1;

        while (leftSide < rightSide){
          
            int tempNumber = numbers[leftSide];
            numbers[leftSide] = numbers[rightSide];
            numbers[rightSide] = temp;

          
            leftSide++;
            rightSide--;
        }

        System.out.println("Reversed array: " + Arrays.toString(numbers));
    }
}

