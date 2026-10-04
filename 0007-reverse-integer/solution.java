class Solution {
    public int reverse(int x) {
         int num=Math.abs(x);
         int digit=0;
         int reverse=0;
        while(num!=0){
            digit=num% 10;
            if(reverse>(Integer.MAX_VALUE -digit)/10){
                return 0;
            }

            reverse=reverse*10+digit;
            num=num/10;
        }
        if(x<0){
            return -(reverse);
        }
        else
        return reverse;
    }
}
