import java.util.NavigableSet;
class Solution {
    public int secondHighest(String s) {
      NavigableSet<Integer> mp = new TreeSet<Integer>();
      
      
      for(char i : s.toCharArray()){
        if(i >= 48 && i <= 57 ){

            mp.add(i-48);

        }


      } 
      if(mp.size()>1){
        mp.pollLast();
        return mp.last();
      }
      else 
        return -1;
    }
}