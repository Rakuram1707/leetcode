class Solution {
    public int countWords(String[] words1, String[] words2) {
        HashMap<String,Integer> map = new HashMap<>();
        HashMap<String,Integer> map1 = new HashMap<>();
        int c=0;
        for(String s : words1)
        {
            map.put(s,map.getOrDefault(s,0)+1);
        }
        for(String s : words2)
        {
            map1.put(s,map1.getOrDefault(s,0)+1);
        }
        for(String s : words1)
        {
            if(map.get(s)==1)
            {
                if( map1.containsKey(s) && map1.get(s)==1)
                {
                    c++;
                }

            }

        }
        return c;
    }
}