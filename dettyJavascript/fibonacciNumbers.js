let presentNumber = 0;
let nextNumber = 1;
let numbers = "";

while (presentNumber <= 100) {
    numbers += presentNumber + " ";

    nextNumber = presentNumber + nextNumber;
    presentNumber = nextNumber - presentNumber;
}

console.log(numbers.toString());


