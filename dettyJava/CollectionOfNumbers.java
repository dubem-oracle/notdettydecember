import java.util.Arrays;
public class Main{
    public static boolean[] collection(int[] numbers){
        boolean[] converted_set = new boolean[numbers.length];
        int count = 0;

        for (int index : numbers){
            if (index % 2 == 0){
                converted_set[count] = true;
            } else {
                converted_set[count] = false;
            }
            count++;
        }

        return converted_set;
    }

    public static void main(String[] args){
        int[] numbers = {4, 7, 8, 9, 46, 25};
        System.out.println(Arrays.toString(collection(numbers)));
    }
}
