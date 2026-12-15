class Solution {
    public String[] findRestaurant(String[] list1, String[] list2) {
        ArrayList<String> arr=new ArrayList<>();
        int min= Integer.MAX_VALUE;
        for(int i=0;i<list1.length;i++){
            for(int j=0;j<list2.length;j++){
            if(list1[i].equals(list2[j])){
                  int a=i+j;
                 if(min>a){
                    min = a;
                    arr.clear();
                    arr.add(list1[i]);
                 }
                 else if(a==min){
                    arr.add(list1[i]);
                 }
                 break;
            }
            }
        }
       String []res=new String[arr.size()];
        for(int i=0;i<arr.size();i++){
            res[i]=arr.get(i);
        }
        return res;
    }
}