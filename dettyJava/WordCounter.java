public class WordCounter{
    public static void main(String[] args) {
        String sentence = "You have all the greatest have had.";
        
        
        String[] word = sentence.split(" ");
        
        int count = 0;
        
       
        for (String word : words){
            if (word.length() > 5){
                count++;
            }
        }
        
        System.out.println("The Length of the words in " + sentence + "is "+ count);
    }
}




