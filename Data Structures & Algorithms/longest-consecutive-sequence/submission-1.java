class Solution {
    // int[] parent;
    // int[] size;
    // public int find(int x){
    //     if(parent[x]!=x){
    //         parent[x]=find(parent[x]);
    //     }
    //     return parent[x];  
    
    // }
    // public boolean union(int u,int v){
    //     int rootu=find(u);
    //     int rootv=find(v);
    //     if(rootu==rootv){
    //         return false;
    //     }
    //     if(size[rootu]<size[rootv]){
    //         int temp=rootu;
    //         rootu=rootv;
    //         rootv=temp;
    //     }
    //     parent[rootv]=rootu;
    //     size[rootu]+=size[rootv];
    //     return true;
    // }
    public int longestConsecutive(int[] nums) {
        int n=nums.length;
        // parent=new int[n];
        // for(int i=0;i<n;i++){
        //     parent[i]=i;
        //     size[i]=1;
        // }
        if(n==0){
            return 0;
        }
        HashSet<Integer>con=new HashSet<>();
        for(int i=0;i<n;i++){
            con.add(nums[i]);
        }
        
        int longest=1;
        for(int i=0;i<n;i++){
            int count=1;
            int current= nums[i];
            if(!con.contains(nums[i]-1)){
                while(con.contains(current+1)){
                count++;
                current++;
                }
            }
            longest=Math.max(longest,count);
        }
       return longest; 
    }
}
