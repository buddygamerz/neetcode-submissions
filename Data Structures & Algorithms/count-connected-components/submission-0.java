class Solution {
     int[] parent;
    int[] size;
    
    public int find(int x){
            if (parent[x]!=x){
                parent[x]=find(parent[x]);
            }
            return parent[x];
        }
    public boolean union(int u,int v){
            int rootu=find(u);
            int rootv=find(v);
            if(rootu==rootv){
                return false;
            }
            if(size[rootu]<size[rootv]){
                int temp=rootu;
                rootu=rootv;
                rootv=temp;
            }
            parent[rootv]=rootu;
            size[rootu]+=size[rootv];
            return true;
        }
    public int countComponents(int n, int[][] edges) {
            parent=new int[n];
            size=new int[n];
            for(int i=0;i<n;i++){
                parent[i]=i;
                size[i]=i;
            }
            int comp=n;
            for(int[] edge:edges){
                if(union(edge[0],edge[1])){
                    comp--;
                }
            }
            return comp;


    }
}
