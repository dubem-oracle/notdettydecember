const numbers = [10, 20, 30, 40, 50];

let left_side = 0;
let right_side = numbers.length - 1;

while (left_side < right_side) {
    let temp_number = numbers[left_side];
    numbers[left_side] = numbers[right_side];
    numbers[right_side] = temp_number;

    left_side++;
    right_side--;
}

console.log("Reversed array:", numbers);

