/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        
        int l = 1, h = n;
        int mid;
        int ans = 1;
        while(l<=h){
            mid = l+ (h-l)/2;
            System.out.println(mid);
            if(isBadVersion(mid) == true){
                ans = mid;
                h = mid-1;
            }
            if(isBadVersion(mid) == false){
                l = mid+1;
            }
        }
        return ans;
    }
}