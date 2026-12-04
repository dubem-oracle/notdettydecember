function collection(numbers){

    let converted_set = [];
    
    
    for (let index of numbers){
        if (index % 2 == 0){
            converted_set.push(true)
        }
        else{
            converted_set.push(false);
        }
    }
            
    return converted_set;
}


int numbers = [4,7,8,9,46,25];
console.log (collection(numbers))






