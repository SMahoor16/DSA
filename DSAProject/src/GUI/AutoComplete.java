package GUI;
import java.util.*;
/**  Trie that can be used to search for stored words with a shared prefix. */
public class AutoComplete {
    private TrieNode root = new TrieNode(null);
    
    /** Creates a trie with the given entries. */
    public AutoComplete(HashSet<String> entries){
        for(String entry : entries){
            char[] chars = entry.toCharArray();
            TrieNode current = root;
            for(char c : chars){
                if(!(current.getChildren().containsKey(c))) current.addChild(new TrieNode(c));
                current = current.getChildren().get(c);
            }
            current.setEnd(true);
        }
    }

    /** adds a new word to the trie */
    public void addEntry(String entry){
        if (entry == null) return;
        TrieNode current = root;
        char[] chars = entry.toCharArray();
            for(char c : chars){
                if(!(current.getChildren().containsKey(c))) current.addChild(new TrieNode(c));
                current = current.getChildren().get(c);
            }
            current.setEnd(true);
    }

    /** removes a word from the trie */
    public void removeEntry(String entry){
        if (entry == null) return;
        removeEntry(root, entry, 0);
    }

    /** helper method for public void removeEntry(String entry) that uses recursion */
    private boolean removeEntry(TrieNode node, String entry, int index) {
        if (index == entry.length()) {
            if (!node.isEnd()) {
                return false; // Word wasn't in trie
            }
            node.setEnd(false);
            return true;
        }
        char c = entry.charAt(index);
        TrieNode child = node.getChildren().get(c);
        if (child == null) {
            return false; //word wasn't in trie
        }
        boolean removed = removeEntry(child, entry, index + 1);
        // Remove only if no other words use
        if (removed && !child.isEnd() && child.getChildren().isEmpty()) {
            node.getChildren().remove(c);
        }
        return removed;
    }

    /** returns all words in the trie with String prefix as their prefix */
    public HashSet<String> buildWords(String prefix){
        HashSet<String> words = new HashSet<>();
        if (prefix == null) return words;
        TrieNode start = root;
        for (char c : prefix.toCharArray()) {
            start = start.getChildren().get(c);
            if (start == null) return words;
        }
        buildWords(prefix, words, start);
        return words;
    }

    /** helper method for public HashSet<String> buildWords(String prefix) using recursion */
    private void buildWords(String prefix, HashSet<String> curr, TrieNode node){
        if(node.isEnd()) {
            curr.add(prefix);
        }
        for(TrieNode n : node.getChildren().values()){
            buildWords(prefix + n.getPrefix(), curr, n);
        }
    }
}

/** class for nodes of AutoComplete. Stores a character that it represents, whether or not its the end of a word in the trie, and its children. */
class TrieNode{
    private Character prefix;
    private HashMap<Character, TrieNode> children = new HashMap<>();
    private boolean isEnd;

    /** constructs a new node with a prefix */
    public TrieNode(Character prefix){
        this.prefix = toLowerCase(prefix);
        isEnd = false;
    }

    /** constructs a new node witha prefix and an endflag */
    public TrieNode(Character prefix, boolean isEnd){
        this.prefix = toLowerCase(prefix);
        this.isEnd = isEnd;
    }

    /** getter for char that the node wraps around */
    public Character getPrefix(){
        return prefix;
    }
    /** setter for prefix */
    public void setPrefix(char prefix){
        this.prefix = toLowerCase(prefix);
    }

    /** getter for children */
    public HashMap<Character, TrieNode> getChildren(){
        return children;
    }

    /** adds a child TrieNode */
    public void addChild(TrieNode child){
        children.put(child.getPrefix(), child);
    }

    /** setter for end flag */
    public void setEnd(Boolean isEnd){
        this.isEnd = isEnd;
    }

    /** getter for end flag */
    public boolean isEnd() {
        return isEnd;
    }

    /** helper for staying case-insensitive, that can take null as an input */
    private static Character toLowerCase(Character c){
        if(c == null) return c;
        else return Character.toLowerCase(c);
    }

   /*  @Override
    public boolean equals(Object obj){
        if(this == obj) return true;
        if(!(obj instanceof TrieNode other)) return false;
        return prefix == other.prefix;
    }

    @Override
    public int hashCode(){
        return Integer.hashCode(prefix);
    } */
}
