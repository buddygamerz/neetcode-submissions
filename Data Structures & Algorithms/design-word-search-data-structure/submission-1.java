class WordDictionary {
    WordDictionary[] children;
    boolean isend;
    public WordDictionary() {
        children=new WordDictionary[26];
        isend=false;
    }

    public void addWord(String word) {
        WordDictionary current=this;
        for(int i=0;i<word.length();i++){
            char c=word.charAt(i);
            int index=c-'a';
            if(current.children[index]==null){
                current.children[index]=new WordDictionary();
            }
            current=current.children[index];
        }
        current.isend=true;
    }

    public boolean search(String word) {
        WordDictionary current=this;
        return dfs(current,word,0);
    }
    public boolean dfs(WordDictionary current,String word,int index){
        if(index==word.length()){
            return current.isend;
        }
        char c=word.charAt(index);
        if(c=='.'){
        for(WordDictionary childi:current.children){
            if(childi!=null&&dfs(childi,word,index+1)){
                return true;
            }
        }
        return false;
        }
        int childindex=c-'a';
        WordDictionary child=current.children[childindex];
        return child!=null&&dfs(child,word,index+1);
    }
}
