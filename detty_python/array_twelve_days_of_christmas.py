array = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12]
day_names = ["first", "second", "third", "fourth", "fifth", "sixth", "seventh", "eighth", "ninth", "tenth", "eleventh", "twelfth"]
gifts = ["a partridge in a pear tree.", "two turtle doves", "three French hens", "four calling birds", "FIVE GOLDEN RINGS!!!!!", "six geese a-laying", "seven swans a-swimming", "eight maids a-milking", "nine ladies dancing", "ten lords a-leaping", "eleven pipers piping", "twelve drummers drumming"]
	
for index in range(0,12):
    total_gifts = ""
    for gift_index in range(index, -1, -1):
        if gift_index == 0 and index > 0:
            total_gifts += "and " + gifts[gift_index]
        elif gift_index == 0:
            total_gifts += gifts[gift_index]
        else:
            total_gifts += gifts[gift_index] + ", "


    print(f"On the {day_names[index]} day of Christmas, my true love sent to me {total_gifts}")
    print()
