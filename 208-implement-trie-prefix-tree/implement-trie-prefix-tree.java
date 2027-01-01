class Trie {

class TrieNode{
    TrieNode[] children=new TrieNode[26];
     boolean isEndOfWord = false;
}
private TrieNode root;
    public Trie() {
   root=new TrieNode();    
    }
    
    public void insert(String word) {
       TrieNode curr=root;
       for(char ch:word.toCharArray()) {
        int index=ch-'a';

        if(curr.children[index]==null){
            curr.children[index]=new TrieNode();
        }
        curr=curr.children[index];
       }
       curr.isEndOfWord=true;
    }
    
    public boolean search(String word) {
     TrieNode node=searchPrefix(word);
     return node!=null && node.isEndOfWord;
         }
    
    public boolean startsWith(String prefix) {
        return searchPrefix(prefix)!=null;
    }
    private TrieNode searchPrefix(String str){
        TrieNode curr=root;
        for(char ch:str.toCharArray()){
            int index=ch-'a';
            if(curr.children[index]==null){
                return null;
            }
            curr=curr.children[index];
        }
        return curr;
    }
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */