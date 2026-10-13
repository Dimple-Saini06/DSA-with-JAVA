class productArray{
    static int[] ans(int nums[]){
        int n = nums.length;
        int ans[] = new int[n];
        
        ans[0] = 1;
        for(int i=1;i<n;i++){
            ans[i] = ans[i-1] * nums[i-1];
            System.out.println(ans[i] + " prefix"); 
        }

        int suffix = 1;
        for(int i=n-2; i>=0; i--){
            suffix *= nums[i+1];
            ans[i] *= suffix;
            System.out.println(ans[i] + " suffix");
        }

        return ans;
    }

    public static void main(String args[]){
        int nums[] = {1,2,3,4};
        int ans[] = ans(nums);

        for(int i=0;i<ans.length;i++){
            System.out.print(ans[i]);
        }
    }
}