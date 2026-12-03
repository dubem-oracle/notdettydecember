public class NegativeCounter{
	public static void main (String[] args){
	int [] numbers = {5, 8, -4, -2, -7};
	System.out.println("The negative numbers in this array is: " + Largest(numbers));
	}
	
	public static int Largest(int [] numbers){
	int count = 0;
	
	for (int index = 0; index< numbers.length; index++){
	  if(numbers[index] < 0){
		count+=1;
	  }
	}
	
	return count;
	}
}
