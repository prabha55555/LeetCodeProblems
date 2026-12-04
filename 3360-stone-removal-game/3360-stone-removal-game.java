class Solution {
    public boolean canAliceWin(int n) {

        if(n<10){
            return false;
        }

        int total =10;

        int a =0;

        int count=0;

        while(n>0){
            n=n-total;
            total--;
            count++;
            if(n<total){
                if(count%2==1){
                    a++;
                    return true;
                }
                return false;
            }
        }

        return (a==1)?true:false;
        
    }
}