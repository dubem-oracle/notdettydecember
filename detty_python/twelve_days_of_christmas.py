def day_name(gifts):
    match gifts:
        case 1:
            return "first"
        case 2:
            return "second"
        case 3:
            return "third"
        case 4:
            return "fourth"
        case 5:
            return "fifth"
        case 6:
            return "sixth"
        case 7:
            return "seventh"
        case 8:
            return "eighth"
        case 9:
            return "ninth"
        case 10:
            return "tenth"
        case 11:
            return "eleventh"
        case 12:
            return "twelfth"
        

def given_gifts(gifts):
    match gifts:
        case 1:
            return "a partridge in a pear tree."
        case 2:
            return "two turtle doves and a partridge in a pear tree."
        case 3:
            return "three French hens, two turtle doves and a partridge in a pear tree."
        case 4:
            return "four calling birds, three French hens, two turtle doves and a partridge in a pear tree."
        case 5:
            return "FIVE GOLDEN RINGS!!!!!, four calling birds, three French hens, two turtle doves and a partridge in a pear tree."
        case 6:
            return "six geese a-laying, FIVE GOLDEN RINGS!!!!!, four calling birds, three French hens, two turtle doves and a partridge in a pear tree."
        case 7:
            return "seven swans a-swimming, six geese a-laying, FIVE GOLDEN RINGS!!!!!, four calling birds, three French hens, two turtle doves and a partridge in a pear tree."
        case 8:
            return "eight maids a-milking, seven swans a-swimming, six geese a-laying, FIVE GOLDEN RINGS!!!!!, four calling birds, three French hens, two turtle doves and a partridge in a pear tree."
        case 9:
            return "nine ladies dancing, eight maids a-milking, seven swans a-swimming, six geese a-laying, FIVE GOLDEN RINGS!!!!!, four calling birds, three French hens, two turtle doves and a partridge in a pear tree."
        case 10:
            return "ten lords a-leaping, nine ladies dancing, eight maids a-milking, seven swans a-swimming, six geese a-laying, FIVE GOLDEN RINGS!!!!!, four calling birds, three French hens, two turtle doves and a partridge in a pear tree."
        case 11:
            return "eleven pipers piping, ten lords a-leaping, nine ladies dancing, eight maids a-milking, seven swans a-swimming, six geese a-laying, FIVE GOLDEN RINGS!!!!!, four calling birds, three French hens, two turtle doves and a partridge in a pear tree."
        case 12:
            return "twelve drummers drumming, eleven pipers piping, ten lords a-leaping, nine ladies dancing, eight maids a-milking, seven swans a-swimming, six geese a-laying, FIVE GOLDEN RINGS!!!!!, four calling birds, three French hens, two turtle doves and a partridge in a pear tree."
       

for gifts in range(1, 13):
    print("On the " + day_name(gifts) + " day of Christmas, my true love sent to me " + given_gifts(gifts))
    print()
