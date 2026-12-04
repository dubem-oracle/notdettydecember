function removeDuplicateIn(array) {
    let first_array = new Array(array.length).fill(0);
    let counter = 0;
    for (let index = 0; index < array.length; index++) {
        for (let firstIndex = 0; firstIndex < array.length; firstIndex++) {
            if (array[index] == first_array[firstIndex]) {
                break;
            }
            if (array[index] != first_array[firstIndex] && firstIndex == array.length - 1) {
                first_array[counter] = array[index];
                counter++;
            }
        }
    }
    let newArray = [];
    for (let index = 0; index < counter; index++) {
        newArray[index] = first_array[index];
    }
    return newArray;
}

let array = [2, 3, 3, 3, 3, 3, 4, 5, 6, 4, 4, 3, 2, 7];
console.log(removeDuplicateIn(array));
