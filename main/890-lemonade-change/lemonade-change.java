class Solution {
    public boolean lemonadeChange(int[] bills) {
        int s1=0,s2=0;

        for(int i=0;i<bills.length;i++){
           if(bills[i]==5) s1++;
           else if(bills[i]==10){
            if(s1<=0) return false;
            s1--;
            s2++;
           }
           else{
            if(s2>0 && s1>0){
                s2--; s1--;
            }
            else if(s1>=3){
                s1=s1-3;
            }
            else return false;
           }
        }
        return true;
    }
}