class Solution {
    public int firstUniqChar(String s) {
        HashMap<Character,Integer> fre = new HashMap<>();
        char[] ch = s.toCharArray();
        for(int i = 0 ; i < ch.length ; i++ ){
            fre.put(ch[i],fre.getOrDefault(ch[i],0)+1);
        }
        char ans =' ';
        System.out.println(fre);
        for(char c : fre.keySet()){
            
            if(fre.get(c)==1){
                ans = c;
                break;
            }
        }

        if(ans==' '){
            return -1;
        }

        for(int i = 0 ; i < ch.length ; i++ ){
            if(fre.get(ch[i])==1){
                return i;
            }
        }

        return ans;

    }
}