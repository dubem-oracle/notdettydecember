public class Day4Breakfast3{
    public static int findIndex(int[] num, int target) {
        for (int index = 0; index < number.length; index++) {
            if (number[index] == target) {
                return index;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] numbers = {34, 12, 56, 87, 93};
        System.out.println(findIndex(numbers, 56));
        System.out.println(findIndex(numbers, 24));
    }
}
