import java.util.Scanner;
import java.util.Arrays;
	public class RemoveDuplicateIn{
		public static void main (String [] args){
			int [] array = {5,2,8,5,8,8,5,7,7,1,8,5,4,7};
			System.out.println(Arrays.toString(removeDuplicateIn(array)));
		} 
		public static int[] removeDuplicateIn(int[] array){
		int firstIndex = 0;
			int [] firstIndex = new int[array.length];
			int counter = 0;
			for (int index = 0; index < array.length; index++){
				for ( firstIndex = 0; firstIndex < array.length; firstIndex++){
					if (array[index]== first_array[firstIndex]){
						break;
						}
						if (array[index] != first_array[firstIndex] && firstIndex == array.length-1){
						first_array[counter] = array[index];
						counter++;
						}
					
				}
				
			}
			int [] new_array = new int [counter];
			for (int index = 0; index < new_array.length; index++){
				new_array[index] = first_array[index];
			}
			return new_array;
		}
	}
	
	 
    
