class Solution {
    public int largestInteger(int[] nums, int k) {
        int n=nums.length;
        Map<Integer,Integer> freqMap=new HashMap<>();
        for(int i=0;i<=n-k;i++){
            Set<Integer> st=new HashSet<>();
            for(int j=i;j<i+k;j++){
                st.add(nums[j]);
            }
            for(int nu:st) freqMap.put(nu,freqMap.getOrDefault(nu,0)+1);
        }
        int l=-1;
        for(int nu:freqMap.keySet()){
            if(freqMap.get(nu)==1){
                l=Math.max(l,nu);
            }
        }
        return l;
    }
}