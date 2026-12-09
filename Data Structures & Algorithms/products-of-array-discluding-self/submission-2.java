class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] pref = new int[nums.length];
        int[] post = new int[nums.length];

        pref[0] = 1;
        post[nums.length - 1] = 1;
        for(int i=1; i<nums.length; i++){
            pref[i] = nums[i-1] * pref[i-1];
        }

        for(int i=nums.length-2; i>=0; i--){
            post[i] = nums[i+1] * post[i+1];
        }

        int[] ans = new int[nums.length];
        for(int i=0; i<nums.length; i++){
            ans[i] = pref[i] * post[i];
        }

        return ans;
    }
}  

/*
1. Setup pref and post calcs
2. to determine p[i] = pref[i-1] + pref[i+1]
3. edge:
    - p[0] = 1 * pref[i+1]
    - p[len(p) - 1] = pref[i-i] * 1

1 2 4 6
pref = 1 1 2 8
post = 48 24 6 1

p = post[0], 

T(n) = O(n)
S(n) = O(n)
*/
