import java.util.Arrays;
public class CollectionOfStrings{
    public static int[] collection(String[] words){
        int[] second_set = new int[words.length];
        int count = 0;

        for (String letters : words){
            int length = letters.length();
            if (length > 0){
                second_set[count] = length;
                count++;
            }
        }

        return converted_set;
    }

    public static void main(String[] args){
        String[] words = {"apple", "basket", "sand", "banana"};
        System.out.println(Arrays.toString(collection(words)));
    }
}
