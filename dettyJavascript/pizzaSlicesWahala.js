const prompt = require ("prompt-sync")();

    let guest = Number(prompt("Enter Number of guests: "));

    let pizzaSize = 0;
    let pricePerBox = 0;
    let numberOfBoxes = 0;
    let remaining = 0;
    let price = 0;

    console.log("Enter Type of Pizza\n");
    console.log("1. Sapa Size\n");
    console.log("2. Small Money\n");
    console.log("3. Big Boys\n");
    console.log("4. Odogwu\n");
    
    let choice = Number(prompt("Enter your Choice: "));

        if (choice === 1){
            pizzaSize = 4;
            pricePerBox = 2500;
        }
        else if (choice === 2){
            pizzaSize = 6;
            pricePerBox = 2900;
        }
        else if (choice === 3){
            pizzaSize = 8;
            pricePerBox = 4000;
        }
        else if (choice === 4){
            pizzaSize = 12;
            pricePerBox = 5200;
        }
        else{
            console.log("Invalid input");
        }


        if (pizzaSize != 0){
            if (guest % pizzaSize == 0){
                numberOfBoxes = guest / pizzaSize;
            }
            else{
                numberOfBoxes = (guest / pizzaSize) + 1;
            }

            remaining = numberOfBoxes * pizzaSize - guest;

            price = numberOfBoxes * pricePerBox;

            console.log("The Amount of boxes of pizza that should be bought: " + numberOfBoxes + " " + "box(es)");

            console.log("The remaining slices: " + remaining + " " + "slices");

            console.log("The total price: " +  price);
        }
    
