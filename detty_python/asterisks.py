star = ""
while True:
    number = int(input("ENTER ONLY NUMBERS BETWEEN 1 AND 15(ENTER 22 TO STOP): "))

    if number <= 1 or number >= 15:
        print("INVALID NUMBER");

    if number == 22:
        break
     
    if number > 1 and number < 15:
        star += "*" * number + "\n"

print(star, end="")
