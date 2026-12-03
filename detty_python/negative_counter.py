def negative_counter(number):
    counter = 0
    
    for index in range(0, len(number)):
        if (number[index] < 0):
            counter+=1
            
    return counter

numbers = [5, 8, -4, -2, -7]
print("The negative numbers in this array is: ", negative_counter(numbers));



