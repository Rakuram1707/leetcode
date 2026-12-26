class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer> map = new HashMap<>();
        ArrayList<Integer> list = new ArrayList<>();

        for(int num : bulbs)
        {
            map.put(num,map.getOrDefault(num,0)+1);
        }
        for(int n : map.keySet())
        {
            if(map.get(n)%2==1)
            {
                list.add(n);
            }

        }
        Collections.sort(list);
        return list;
        
    }
}