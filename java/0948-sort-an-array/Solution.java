class Solution {
    int partition(int[] nums, int low, int high){
        int rand=low+(int)(Math.random()*(high-low+1));
        int t=nums[rand];
        nums[rand]=nums[high];
        nums[high]=t;
        int pivot=nums[high];
        int i=low-1;
        for(int j=low;j<high;j++){
            if(nums[j]<pivot){
                i++;
                int temp=nums[i];
                nums[i]=nums[j];
                nums[j]=temp;
            }
        }
        int temp=nums[i+1];
        nums[i+1]=nums[high];
        nums[high]=temp;
        return i+1;
    }
    void quicksort(int[] nums, int low, int high){
        if(low<high){
            int p=partition(nums, low, high);
            quicksort(nums, low, p-1);
            quicksort(nums, p+1, high);

        }
    }
    public int[] sortArray(int[] nums) {
        quicksort(nums, 0, nums.length-1);
        return nums;
    }
}