class Solution {
    public List<Integer> addToArrayForm(int[] num, int k) {
        ArrayList<Integer> list=new ArrayList<>();

        for(int i=num.length-1;i>=0;i--){
            int sum=num[i]+k;
            num[i]=sum%10;
            k=sum/10;

            if(k==0){
                break;
            }
        }

        for(int i=0;i<num.length;i++){
            list.add(num[i]);
        }
        while(k>0){
            list.add(0,k%10);
            k/=10;
        }

        return list;
    }
}
