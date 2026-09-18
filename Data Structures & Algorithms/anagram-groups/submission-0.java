class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> res = new ArrayList<>();
        HashMap <String, List<Integer>> map = new HashMap<>();
        int i =0;
        for(String s :strs){
            char [] charArray = s.toCharArray();
            Arrays.sort(charArray);
            String key = Arrays.toString(charArray);
            map.computeIfAbsent(key,k->new ArrayList<>()).add(i);
            i++; 
        }
        for(Map.Entry<String, List<Integer>>entry:map.entrySet()){
            List<String> group = new ArrayList<>();
            for(Integer val:entry.getValue()){
                group.add(strs[val]);
            }
            res.add(group);
        }
        return res;
    }
}
