public class SecondLargestElement{
	public static void main (String[] args){
	int [] numbers = {6, 9, 4, 3, 8};
	int [] collections = {2, 1, 5, 7, 4};
	System.out.println(Largest(numbers));
	System.out.println("The second largest number in this array is : " + Largest(numbers,collections));
	}
	
	public static int Largest(int [] numbers){
	int largest = 0;
	for (int index = 0; index< numbers.length; index++){
		if (number[0] > number[1])
			 return number[1];
	}
			return number[0];	
	}

	public static int Largest(int [] numbers, int[] collections){
	int index = 0;
	for ( index = 0; index< numbers.length; index++){
		for (int count = 0; count< collections.length; count++){
		if (numbers[index] > collections[count])
			 return collections[count];
	  }
				
	}

	return numbers[index];
}
}
