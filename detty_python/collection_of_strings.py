def collection(words):

    converted_set = []

    for letters in words:
        length = len(letters)
        if length > 0:
            converted_set.append(length)
            
    return converted_set


words = ["apple", "basket", "sand", "banana"]
print(collection(words))

