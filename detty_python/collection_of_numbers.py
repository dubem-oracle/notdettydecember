def collection(numbers):
    converted_set = []
    
    for index in numbers:
        if index % 2 == 0:
            converted_set.append(True)
        else:
            converted_set.append(False)
            
            
    return converted_set


numbers = [4,7,8,9,46,25]
print(collection(numbers))






