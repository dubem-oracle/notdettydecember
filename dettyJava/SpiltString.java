public class SpiltString{
  public static void main(String[] args){

      String input = "Jesus is King";

      String[] result = splitStrings(input);

      System.out.println(Arrays.toString(result));
  }
}



public static String[] splitStrings(String input){
    String[] words = input.split(" ");

    return words;
}



