class Solution {
    public int firstMatchingIndex(String s) {

        int n = s.length();

        int min= Integer.MAX_VALUE;

        for(int i=0;i<=n/2;i++){
            if(s.charAt(i)==s.charAt(n-i-1)){
                min=Math.min(min,i);
            }
        }

        return min==Integer.MAX_VALUE?-1 : min;
        
    }
}