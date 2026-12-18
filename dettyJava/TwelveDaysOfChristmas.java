public class TwelveDaysOfChristmas {
    public static void main(String[] args) {
    
        for (int gifts = 1; gifts <= 12; gifts++) {
        
            System.out.println("On the " + dayName(gifts) + " day of Christmas, my true love sent to me " + givenGifts(gifts));
            System.out.println();
        }
    }

    public static String dayName(int gifts) {
        return switch (gifts) {
            case 1 -> "first";
            case 2 -> "second";
            case 3 -> "third";
            case 4 -> "fourth";
            case 5 -> "fifth";
            case 6 -> "sixth";
            case 7 -> "seventh";
            case 8 -> "eighth";
            case 9 -> "ninth";
            case 10 -> "tenth";
            case 11 -> "eleventh";
            case 12 -> "twelfth";
            default -> "";
        };
    }

    public static String givenGifts(int gifts) {
        return switch (gifts) {
            case 1 -> "a partridge in a pear tree.";
            case 2 -> "two turtle doves and a partridge in a pear tree.";
            case 3 -> "three French hens, two turtle doves and a partridge in a pear tree.";
            case 4 -> "four calling birds, three French hens, two turtle doves and a partridge in a pear tree.";
            case 5 -> "FIVE GOLDEN RINGS!!!!!, four calling birds, three French hens, two turtle doves and a partridge in a pear tree.";
            case 6 -> "six geese a-laying, FIVE GOLDEN RINGS!!!!!, four calling birds, three French hens, two turtle doves and a partridge in a pear tree.";
            case 7 -> "seven swans a-swimming, six geese a-laying, FIVE GOLDEN RINGS!!!!!, four calling birds, three French hens, two turtle doves and a partridge in a pear tree.";
            case 8 -> "eight maids a-milking, seven swans a-swimming, six geese a-laying, FIVE GOLDEN RINGS!!!!!, four calling birds, three French hens, two turtle doves and a partridge in a pear tree.";
            case 9 -> "nine ladies dancing, eight maids a-milking, seven swans a-swimming, six geese a-laying, FIVE GOLDEN RINGS!!!!!, four calling birds, three French hens, two turtle doves and a partridge in a pear tree.";
            case 10 -> "ten lords a-leaping, nine ladies dancing, eight maids a-milking, seven swans a-swimming, six geese a-laying, FIVE GOLDEN RINGS!!!!!, four calling birds, three French hens, two turtle doves and a partridge in a pear tree.";
            case 11 -> "eleven pipers piping, ten lords a-leaping, nine ladies dancing, eight maids a-milking, seven swans a-swimming, six geese a-laying, FIVE GOLDEN RINGS!!!!!, four calling birds, three French hens, two turtle doves and a partridge in a pear tree.";
            case 12 -> "twelve drummers drumming, eleven pipers piping, ten lords a-leaping, nine ladies dancing, eight maids a-milking, seven swans a-swimming, six geese a-laying, FIVE GOLDEN RINGS!!!!!, four calling birds, three French hens, two turtle doves and a partridge in a pear tree.";
            default -> "";
        };
    }
}
