class Solution {
    public int uniqueMorseRepresentations(String[] words) {
        String []arr={".-","-...","-.-.","-..",".","..-.","--.","....","..",
        ".---","-.-",".-..","--","-.","---",".--.","--.-",".-.","...","-","..-","...-",".--","-..-","-.--","--.."};

        HashSet<String> l=new HashSet<>();
        for(int i=0;i<words.length;i++){
            String res="";
            for(int j=0;j<words[i].length();j++){
                 int index=words[i].charAt(j) - 'a';
                 res+=arr[index];
            }
            l.add(res);
        }
        return l.size();
    }
}