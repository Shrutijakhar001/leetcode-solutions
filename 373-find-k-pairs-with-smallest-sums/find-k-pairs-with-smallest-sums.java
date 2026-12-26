class Solution {
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        List<List<Integer>> result=new ArrayList<>();
        int m=nums1.length;
        int n=nums2.length;
        if(m==0 || n==0 || k==0){
            return result;
        }
        PriorityQueue<int[]>pq=new PriorityQueue<>((a,b)->Integer.compare(a[0],b[0]));
        Set<String> visited=new HashSet<>();
        pq.offer(new int[]{nums1[0]+nums2[0],0,0});
        visited.add("0,0");
        while(k>0 && !pq.isEmpty()){
            int[] temp =pq.poll();
            int sum=temp[0];
           int i=temp[1];
           int j=temp[2];
            result.add(Arrays.asList(nums1[i],nums2[j]));
            if(j+1<n && visited.add(i+"," + (j+1))){
                pq.offer(new int[]{nums1[i] + nums2[j+1],i,j+1});
            }
            if(i+1<m && visited.add((i+1)+","+j)){
                pq.offer(new int[]{nums1[i+1]+nums2[j],i+1,j});
            }
            k--;
        }
        return result;
        
    }
}