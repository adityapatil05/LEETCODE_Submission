class Solution {
    public int largestAltitude(int[] gain) {
        int ans=0;
        int current=0;
      for(int i=0;i<gain.length;i++){
        current +=gain[i];
        ans=Math.max(ans,current);
      }
      return ans;
    //     for(int j=1;j<gain.length-1;j++){
    //         if(gain[i]>gain[j]){
                
    //         }
    //         else gain[j]=ans;
    //     }
    //   }
    //   return ans;
    }
}
