class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<String>list=new ArrayList<>();
        HashMap<String,List<String>>hm=new HashMap<>();
        for(String str:strs){
            int flag[]=new int[26];
            String s="";
            for(int i=0; i<str.length(); i++){
                flag[str.charAt(i)-'a']++;
            }
            for(int i=0; i<26;i++){
                if(flag[i]>0){
                    while(flag[i]-->0){
                        s+='a'+i;
                    }
                }
            }
            if(!hm.containsKey(s)){
                hm.put(s,new ArrayList<>());
            }
            hm.get(s).add(str);

        }
        return new ArrayList<>(hm.values());
        
    }
}
