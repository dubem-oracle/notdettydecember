def Sorting(numbers):
    for index in range(len(numbers)):
        for count in range(1, len(numbers)):
            if numbers[count - 1] > numbers[count]:
                temp = numbers[count]
                numbers[count] = numbers[count - 1]
                numbers[count - 1] = temp

    counter = 0

    for counter in range(len(numbers)):
        print(numbers[counter], end=" ")

    return counter


numbers = [34, 14, 65, 23, 45]
print("The Sorted numbers: ", end="")
Sorting(numbers)
print()
