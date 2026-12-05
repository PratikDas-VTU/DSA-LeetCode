class Solution {
    public int[] createTargetArray(int[] nums, int[] index) {
        ArrayList<Integer> list = new ArrayList<>();
    
        for(int i = 0;i<nums.length;i++){
            int in = index[i];
            list.add(in,nums[i]);    
        }
        int[] target = new int[nums.length];
        for(int i = 0;i<nums.length;i++){
            target[i] = list.get(i);
        }
        return target;
    }
}
