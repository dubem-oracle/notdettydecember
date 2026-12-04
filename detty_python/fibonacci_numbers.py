presentNumber = 0
next_number = 1

while presentNumber <= 100:
    print(presentNumber, end=" ")

    next_number = presentNumber + next_number
    presentNumber = next_number - presentNumber

