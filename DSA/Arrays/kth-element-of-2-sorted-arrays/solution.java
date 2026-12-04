class Solution {
    public int kthElement(int[] a, int[] b, int k) {
        int l1=a.length;
        int l2=b.length;
        int[] ans=new int[l1+l2];
        int i=0;
        int j=0;
        int l=0;
        while(i<l1&&j<l2){
            if(a[i]<b[j]){
                ans[l]=a[i];
                l++;
                i++;
            }else{
                ans[l]=b[j];
                l++;
                j++;
            }
        }
        while(i<l1){
            ans[l]=a[i];
            l++;
            i++;
        }
        while(j<l2){
            ans[l]=b[j];
            l++;
            j++;

        }
return ans[k-1
];
      
    }
}
