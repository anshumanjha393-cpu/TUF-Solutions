class Solution {
    public boolean lemonadeChange(int[] bills) {
        //your code goes here
        
        int bill_5=0;
        int bill_10=0;
        int bill_20=0;
        for(int i=0;i<bills.length;i++){
            if(bills[i]==5){
                bill_5++;
            }
            if(bills[i]==10){
                bill_10++;
                if(bill_5>0){
                    bill_5--;
                }else{
                    return false;
                    
                    
                } 
            }
            if(bills[i]==20){
                bill_20++;
                if(bill_5>=3&&bill_10==0){
                    bill_5-=3;

                }else if(bill_10>0&&bill_5>0){
                    bill_10--;
                    bill_5--;
                }
                else{
                    return false;
                }
               
            }
        }
        return true;

    }
}