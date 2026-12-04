def remove_duplicate_in(array):
    first_array = []
    counter = 0
    for index in range(len(array)):
        for firstIndex in range(len(array)):
            if firstIndex < len(first_array) and array[index] == first_array[firstIndex]:
                break
            if firstIndex == len(array) - 1:
                first_array.append(array[index])
                counter += 1
    new_array = []
    for index in range(counter):
        new_array.append(first_array[index])
    return new_array


array = [2, 3, 3, 3, 3, 3, 4, 5, 6, 4, 4, 3, 2, 7]
print(remove_duplicate_in(array))
