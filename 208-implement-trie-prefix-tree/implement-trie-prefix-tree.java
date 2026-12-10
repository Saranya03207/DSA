class Trie {
    static class Node{
        Node[] child;
        boolean isEnd;
        Node(){
            child=new Node[26];
            isEnd=false;
        }
    }
    Node root;
    public Trie() {
        root=new Node();
    }
    
    public void insert(String word) {
        Node cur=root;

        for(int i=0;i<word.length();i++){
            int j=word.charAt(i)-'a';
            if(cur.child[j]==null){
                cur.child[j]=new Node();
            }
            cur=cur.child[j];
        }
        cur.isEnd=true;

    }
    
    public boolean search(String word) {
        Node cur=root;
        for(int i=0;i<word.length();i++){
            int idx=word.charAt(i)-'a';

            if(cur.child[idx]==null){
                return false;
            }
            cur=cur.child[idx];
        }
        return cur.isEnd;
    }
    
    public boolean startsWith(String prefix) {
        Node cur=root;
        for(int i=0;i<prefix.length();i++){
            int idx=prefix.charAt(i)-'a';

            if(cur.child[idx]==null){
                return false;
            }
            cur=cur.child[idx];
        }
        return true;
    }
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */