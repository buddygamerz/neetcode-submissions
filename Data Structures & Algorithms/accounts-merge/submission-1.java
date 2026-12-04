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
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n=accounts.size();
        parent=new int[n];
        size=new int[n];
        for(int i=0;i<n;i++){
            parent[i]=i;
            size[i]=1;
        }
        HashMap<String,Integer>map=new HashMap<>();
        for(int i=0;i<n;i++){
            for(int j=1;j<accounts.get(i).size();j++){
                String email=accounts.get(i).get(j);
                if(map.containsKey(email)){
                    union(i,map.get(email));
                }
                else{
                    map.put(email,i);
                }
            }
        }
        HashMap<Integer,TreeSet<String>>mergedg=new HashMap<>();
        for(Map.Entry<String,Integer>entry:map.entrySet()){
            String email=entry.getKey();
            int root=find(entry.getValue());
            mergedg.computeIfAbsent(root,k->new TreeSet<>()).add(email);//TreeSet<String> emails = mergedGroups.get(root);
                                                                        // if (emails == null) {
                                                                        //     emails = new TreeSet<>();
                                                                        //     mergedGroups.put(root, emails);
                                                                        // }
                                                                        // emails.add(email);
        }
        List<List<String>>result=new ArrayList<>();
        for(Map.Entry<Integer,TreeSet<String>>entry:mergedg.entrySet()){
            int root=entry.getKey();
            List<String>mergedacc=new ArrayList<>();
            mergedacc.add(accounts.get(root).get(0));//add name
            mergedacc.addAll(entry.getValue());//add all emails
            result.add(mergedacc);

        }
        return result;
    }

}