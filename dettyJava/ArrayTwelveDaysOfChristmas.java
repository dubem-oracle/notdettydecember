public class ArrayTwelveDaysOfChristmas{
	public static void main (String[] args){
	
	int [] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12};
	String[] dayNames = {"first", "second", "third", "fourth", "fifth", "sixth", "seventh", "eighth", "ninth", "tenth", "eleventh", "twelfth"};
	String[] gifts = {"a partridge in a pear tree.", "two turtle doves", "three French hens", "four calling birds", "FIVE GOLDEN RINGS!!!!!", "six geese a-laying", "seven swans a-swimming", "eight maids a-milking", "nine ladies dancing", "ten lords a-leaping", "eleven pipers piping", "twelve drummers drumming"};
	
	for (int index = 0; index < 12; index ++){
	String totalGifts = "";
	  for (int giftIndex = index; giftIndex >= 0; giftIndex--) {
      if (giftIndex == 0 && index > 0) {
          totalGifts += "and " + gifts[giftIndex];
      } 
      else if (giftIndex == 0) {
          totalGifts += gifts[giftIndex];
      } 
      else {
          totalGifts += gifts[giftIndex] + ", ";
      }
    }

  System.out.println("On the " + dayNames[index] + " day of Christmas, my true love sent to me " + totalGifts);
  System.out.println();
	}
	}
}
