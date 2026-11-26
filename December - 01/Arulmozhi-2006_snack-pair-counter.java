public class Solution {
   public int SnackPairCounter(int n,int[] points,int target) {
      int pairCount=0;
      HashMap<Integer,Integer> hm=new HashMap<>();
      for(int j = 0; j < points.length; j++) {
         if(j>=2) hm.put(points[j-2],hm.getOrDefault(points[j-2],0)+1);
         int needed=target-points[j];
         if(hm.containsKey(needed)) pairCount += hm.get(needed);
      }
      return pairCount;
   }
}