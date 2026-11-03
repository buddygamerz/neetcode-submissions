
class PrefixTree {
    PrefixTree[] children;
    boolean isend;
    
    public PrefixTree() {
       children=new PrefixTree[26];//this
       isend=false;
    }
    
    public void insert(String word) {
            PrefixTree current=this;//this
            for(int i=0;i<word.length();i++){
                char c=word.charAt(i);
                int index=c-'a';
            if(current.children[index]==null){
                current.children[index]=new PrefixTree();

            }
            current=current.children[index];
                }
                current.isend=true;
                }
            

    public boolean search(String word) {
            PrefixTree current=this;
            for(int i=0;i<word.length();i++){
            char c=word.charAt(i);
            int index=c-'a';
            if(current.children[index]==null){
                return false;
            }
            current=current.children[index];
        }
        return current.isend;//this
    }

    public boolean startsWith(String prefix) {
            PrefixTree current=this;
            for(int i=0;i<prefix.length();i++){
            char c=prefix.charAt(i);
            int index=c-'a';
            if(current.children[index]==null){
                return false;
            }
            current=current.children[index];
        }
        return true;
    }
}
