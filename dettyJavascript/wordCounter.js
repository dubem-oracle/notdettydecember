const sentence = "You have all the greatest have had.";

const words = sentence.split(" ");


let count = 0;

for (const word of words) {
    if (word.length > 5) {
        count++;
    }
}

console.log("The Length of the words in " + sentence + "is "+ count);
