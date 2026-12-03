class Solution {
    public long sumAndMultiply(int n) {

        if(n<=0)return 0;

        String str = String.valueOf(n);

        String result = "";
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)!='0'){
                result+=str.charAt(i);
            }
        }

        long value = Long.parseLong(result);
        long nn=value;

        int sum=0;

        while(nn!=0){
            sum+=nn%10;
            nn/=10;
        }

        return value * sum;
        
    }
}