numbers = [10, 20, 30, 40, 50]

left_side = 0
right_side = len(numbers) - 1

while left_side < right_side:
    temp_number = numbers[left_side]
    numbers[left_side] = numbers[right_side]
    numbers[right_side] = temp_number

    left_side += 1
    right_side -= 1

print("Reversed array: ", numbers)

