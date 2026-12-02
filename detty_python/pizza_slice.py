guests = int(input("Enter Number of guests: "))
pizza_size = 0
price_per_box = 0
number_of_boxes = 0
remaining = 0
price = 0

print("Enter Type of Pizza\n")
print("1. Sapa Size\n");
print("2. Small Money\n")
print("3. Big Boys\n")
print("4. Odogwu\n")

choice = int(input("Enter your Choice: "))

    if choice == 1:
        pizza_size = 4
        pricePerBox = 2500
    
    elif choice == 2: 
        pizza_size = 6
        pricePerBox = 2900

    elif choice == 3: 
        pizza_size = 8
        pricePerBox = 4000
    
    elif choice == 4: 
        pizza_size = 12
        pricePerBox = 5200
    
    else 
        print("Invalid input")
    

    if pizza_size != 0:

        if guest % pizza_size ==
            numberOfBoxes = guest / pizza_size
        }
        else {
            numberOfBoxes = (guest / pizza_size) + 1;
        }

        remaining = (numberOfBoxes * pizza_size) - guest;

        price = numberOfBoxes * pricePerBox;

        System.out.print(f"\nThe Amount of boxes of pizza that should be bought\n,
            {number_of_boxes} " " box(es)");

        print(f"The remaining slices: {remaining} " " slices")

        print(f"The total price: {price}")
    }
    }
    }
