def love_petals(first_petals, second_petals):
    if (first_petals % 2 == 0 and second_petals % 2 != 0):
        return True
        
    if (second_petals % 2 == 0 and first_petals % 2 != 0):
        return True
        
    else:
        return False
        
        
        
first_petals = int(input("ENTER THE NUMBER OF PETALS: "))
second_petals = int(input("ENTER THE NUMBER OF PETALS: "))

print("THEY ARE IN LOVE: ", love_petals(first_petals, second_petals))
        

    
