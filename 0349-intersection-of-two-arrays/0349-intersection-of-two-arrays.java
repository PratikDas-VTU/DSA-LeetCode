class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        ArrayList<Integer> list = new ArrayList<>();

        for(int i = 0;i<nums1.length;i++){
            if(list.contains(nums1[i])){
                continue;
            }
            else if(check(nums2,nums1[i])){
                list.add(nums1[i]);
            }
        }

        int n = list.size();

        int [] arr = new int[n];

        for(int i = 0;i<n;i++){
            arr[i] = list.get(i);
        }

        return arr;
    }

    static boolean check (int [] nums2 , int n){
        for(int i = 0;i<nums2.length;i++){
            if(n == nums2[i]){
                return true;
            }
        }
        return false;
    }
}
