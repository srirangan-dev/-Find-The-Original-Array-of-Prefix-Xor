class Solution {
    public int[] findArray(int[] nums) {
    int n=nums.length;
    int arr[]=new int[n];

    arr[0]=nums[0];

    for(int i=1;i<n;i++){
        arr[i]=nums[i]^nums[i-1];
    }

    return arr;



        
    }
}
