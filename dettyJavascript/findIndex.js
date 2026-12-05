function findIndex( num,  target) {
        for (let index = 0; index < number.length; index++) {
            if (number[index] == target) {
                return index;
            }
        }
        return -1;
    }

let numbers = [34, 12, 56, 87, 93];
console.log(findIndex(numbers, 56));
console.log(findIndex(numbers, 24));

