public class SortedArray{
	  
   public static void main(String [] args){
   
   int [] numbers = {34,14,65,23,45};
   System.out.print("The Sorted numbers: ");
   Sorting(numbers);
   
   System.out.println();
   }


  public static int Sorting(int [] numbers){
    
    for (int index = 0; index < numbers.length; index++){

      for(int count = 1; count <= numbers.length - 1; count++){

	      if(numbers[count - 1] > numbers[count]){
	    
		      int temp = numbers[count];
		      numbers[count] = numbers[count - 1];
		      numbers[count - 1] = temp;
	      }
      }
    }
      int counter =0;
       
      for(counter = 0; counter < numbers.length; counter++){
        System.out.print(numbers[counter] +" ");
      }
      return (counter);


  }


}


