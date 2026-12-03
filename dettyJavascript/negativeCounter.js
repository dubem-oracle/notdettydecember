let [] numbers = {5, 8, -4, -2, -7};
console.log("The negative numbers in this array is: " + Largest(numbers));



let count = 0;

for (let index = 0; index< numbers.length; index++){
  if(numbers[index] < 0){
	count+=1;
  }
}

return count;

