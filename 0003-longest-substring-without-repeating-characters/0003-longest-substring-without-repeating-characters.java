class Solution {
    public int lengthOfLongestSubstring(String s) {
        int sl,ws=0,i,ml=0,lft=0,rt;
        sl=s.length();

        int ch[]=new int[128];
        
        for(rt=0;rt<sl;rt++){
            char cc=s.charAt(rt);
            ch[cc]++;

            while(ch[cc]>1){
                ch[s.charAt(lft)]--;
                lft++;
            }
            ml=Math.max(ml,rt-lft+1);
            
        }
        return ml;
    }
}