class Solution {
    public boolean isAnagram(String s, String t) {
        ArrayList<Character> arr=new ArrayList<>();
        for(int i=0;i<t.length();i++){
            arr.add(t.charAt(i));
        }
        int a=0;
        for(int i=0;i<s.length();i++){
              for(int j=0;j<arr.size();j++){
                a=i;
                if(s.charAt(i)==arr.get(j)){
                    arr.remove(j);
                    break;
                }
              }
        }
        if(arr.size()==0 && a==s.length()-1){
            return true;
        }
        return false;
    }
}