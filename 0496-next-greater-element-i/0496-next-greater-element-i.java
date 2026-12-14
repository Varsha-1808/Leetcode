class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int []num=new int[nums1.length];
        int max=0,t=0,c=0;
        for(int i=0;i<nums1.length;i++){
            for(int j=0;j<nums2.length;j++){
                if(nums1[i]==nums2[j]){
                    max=nums1[i];
                   for(int k=j;k<nums2.length-1;k++){
                    if(nums2[k+1]>max){
                        max=nums2[k+1];
                        num[t]=max;
                        c=1;
                        break;
                    }
                   }
                }
                if(c==1){
                    c=0;
                    break;
                }
                else{
                     num[t]=-1;
                }
            }
            t++;
        }
        return num;
    }
}