
def rider_wages (number_of_Deliveries):
    
        base_pay = 5000
        total_pay = 0

        if number_of_Deliveries <= 0 or number_of_Deliveries > 100:
            print("OUT OF BOUND - NO PAY");

        elif (number_of_Deliveries > 0 and number_of_Deliveries < 50):
            total_pay = number_of_Deliveries * 160 + base_pay

        elif (number_of_Deliveries >= 50 and number_of_Deliveries <= 59):
            total_pay = number_of_Deliveries * 200 + base_pay

        elif (number_of_Deliveries >= 60 and number_of_Deliveries <= 69):
            total_pay = number_of_Deliveries * 250 + base_pay

        elif (number_of_Deliveries >= 70 and number_of_Deliveries <= 100):
            total_pay = number_of_Deliveries * 500 + base_pay

            return total_pay
        
number_of_Deliveries = int(input("ENTER YOUR NUMBER OF DELIVERIES: "))

print("Your wages for the day: ", rider_wages (number_of_Deliveries));

