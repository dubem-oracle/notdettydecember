const prompt = require ("prompt-sync")();
 
    let numberOfDeliveries = prompt ("ENTER YOUR NUMBER OF DELIVERIES: ");
    
    console.log("Your wages for the day: " + riderWages (numberOfDeliveries));
    
    
function riderWages (numberOfDeliveries){
    
      let basePay = 5000;
      let totalPay = 0;
      
      if (numberOfDeliveries <= 0 || numberOfDeliveries > 100){
        System.out.println("OUT OF BOUND - NO PAY");
      }
      else if (numberOfDeliveries > 0 && numberOfDeliveries < 50){
        totalPay = numberOfDeliveries * 160 + basePay;
      }
      else if (numberOfDeliveries >= 50 && numberOfDeliveries <= 59){
        totalPay = numberOfDeliveries * 200 + basePay;
      }
      else if (numberOfDeliveries >= 60 && numberOfDeliveries <= 69){
        totalPay = numberOfDeliveries * 250 + basePay;
      }
      else if (numberOfDeliveries >= 70 && numberOfDeliveries <= 100){
        totalPay = numberOfDeliveries * 500 + basePay;
      }
      return totalPay;
      
      
}
  
