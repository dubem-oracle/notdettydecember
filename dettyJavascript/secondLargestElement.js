let [] numbers = {6, 9, 4, 3, 8};
let [] collections = {2, 1, 5, 7, 4};
console.log(Largest(numbers));
console.log("The second largest number in this array is : " + Largest(numbers,collections));



let largest = 0;
for (int index = 0; index< numbers.length; index++){
	if (number[0] > number[1] )
		 return number[1];
    }
		return number[0];	
}


let index = 0;
for ( index = 0; index< numbers.length; index++){
	for (let count = 0; count< collections.length; count++){
	if (numbers[index] > collections[count] )
		 return collections[count];
    }
		
}
return numbers[index];

