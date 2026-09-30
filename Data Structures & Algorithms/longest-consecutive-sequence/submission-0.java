class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int i : nums){
            set.add(i);
        }
        int longeststreak = 0;
        for(Integer i : set){
            if(!set.contains(i-1)){
                int currentn = i;
                int currentstreak = 1;
                while(set.contains(currentn+1)){
                    currentn++;
                    currentstreak++;
                }
                longeststreak = Math.max(longeststreak,currentstreak);
            }
        }
        return longeststreak;
    }
}
