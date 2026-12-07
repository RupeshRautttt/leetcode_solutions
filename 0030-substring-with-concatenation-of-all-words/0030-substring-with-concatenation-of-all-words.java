class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> res=new ArrayList<>();
        HashMap<String,Integer> map=new HashMap<>();
        int left=0;
        int m=s.length();
        int al=words.length;
        int sl=words[0].length();
        int totallen=al*sl;
        for(int i=0;i<al;i++){
            map.put(words[i],map.getOrDefault(words[i],0)+1);
        }
        for(int i=0;i<sl;i++){
            left=i;
            int count=0;
            HashMap<String,Integer> seen=new HashMap<>();
            for(int right=i;right+sl<=m;right+=sl){
                String sub=s.substring(right,right+sl);
                if(!map.containsKey(sub)){
                    count=0;
                    seen.clear();
                    left=right+sl;
                    continue;
                }
                seen.put(sub,seen.getOrDefault(sub,0)+1);
                count++;
                while(seen.get(sub)>map.get(sub)){
                    String remove=s.substring(left,left+sl);
                    seen.put(remove,seen.get(remove)-1);
                    left+=sl;
                    count--;
                }
                if(count==al){
                    res.add(left);
                    String remove=s.substring(left,left+sl);
                    seen.put(remove,seen.get(remove)-1);
                    left+=sl;
                    count--;
                }
            }
            
        }
        return res;
        
    }
}