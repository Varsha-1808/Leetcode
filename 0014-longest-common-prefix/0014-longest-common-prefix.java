class Solution {
    public String longestCommonPrefix(String[] strs) {
        String res="";
        if(strs.length==0){
            return res;
        }

        for(int i=0;i<strs[0].length();i++){
            int c=1;
            for(int j=1;j<strs.length;j++){
                if(i<strs[j].length() && strs[0].charAt(i)==strs[j].charAt(i)){
                    c++;
                }
                else{
                   return res;
                }
            }
            if(c==strs.length){
                res+=strs[0].charAt(i);
            }
            
        }
        return res;
    
    }
}