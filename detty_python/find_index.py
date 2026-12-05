def find_index( text,  target) :
	for index in range(len(text)) :
		if (text[index] == target) :
			return index
            
	return -1
    

text = ["Dubem", "Mogul", "Great",]
print(find_index(text, "Dubem"))
print(find_index(text, "Great"))

