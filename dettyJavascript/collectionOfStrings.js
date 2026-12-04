function collection(words){

    let converted_set = [];

    for (let letters of words){
        length = letters.length;
        if (length > 0){
            converted_set.push(length);
        }
    }
            
    return converted_set;
}


let words = ["apple", "basket", "sand", "banana"];
console.log(collection(words));

