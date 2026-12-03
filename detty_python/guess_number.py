secret_number = 12
number = None

while number != secret_number:
    number = int(input("GUESS THE SECRET NUMBER: "))
    
    if number < secret_number:
      print("NUMBER IS TOO LOW")

    elif number > secret_number:
      print("NUMBER IS TOO HIGH");

    else:
        number == secret_number
        print("CONGRATULATIONS!!! NUMBER IS CORRECT")
        break
    

      
