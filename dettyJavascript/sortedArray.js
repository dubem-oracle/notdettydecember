
let [] numbers = {34,14,65,23,45};
  console.log("The Sorted numbers: ");
  Sorting(numbers);
   
  console.log();
   


function Sorting(numbers){
for (let index = 0; index < numbers.length; index++){

  for(let count = 1; count <= numbers.length - 1; count++){

      if(numbers[count - 1] > numbers[count]){
    
	      let temp = numbers[count];
	      numbers[count] = numbers[count - 1];
	      numbers[count - 1] = temp;
      }
  }
}
  let counter =0;
   
  for(counter = 0; counter < numbers.length; counter++){
    console.log(numbers[counter] +" ");
  }
  return (counter);
}

