package GUI;
import java.util.*;
public class AutoComplete {
    private TrieNode root = new TrieNode(null);
    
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

    public void addEntry(String entry){
        TrieNode current = root;
        char[] chars = entry.toCharArray();
            for(char c : chars){
                if(!(current.getChildren().containsKey(c))) current.addChild(new TrieNode(c));
                current = current.getChildren().get(c);
            }
            current.setEnd(true);
    }

    public void removeEntry(String entry){
        removeEntry(root, entry, 0);
    }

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

    public ArrayList<String> buildWords(String prefix){
        TrieNode start = root;
        try {
            char[] chars = prefix.toCharArray();
            for(char c : chars){
                start = start.getChildren().get(c);
            }
            ArrayList<String> words = new ArrayList<>();
            buildWords(prefix.substring(0, prefix.length() - 1), words, start);
            return words;
        } catch (Exception e) {
            return null;
        }
    }

    private void buildWords(String prefix, ArrayList<String> curr, TrieNode node){
        if(node == null) {
            curr.add(prefix);
            return;
        }
        if(node.getChildren() == null || node.getChildren().isEmpty()){
            curr.add(prefix + node.getPrefix());
            return;
        }
        if(node.isEnd()) curr.add(prefix + node.getPrefix());
        for(TrieNode n : node.getChildren().values()){
            buildWords(prefix + node.getPrefix(), curr, n);
        }
    }
}

class TrieNode{
    private Character prefix;
    private HashMap<Character, TrieNode> children = new HashMap<>();
    private boolean isEnd;

    public TrieNode(Character prefix){
        this.prefix = prefix;
        isEnd = false;
    }

    public TrieNode(Character prefix, boolean isEnd){
        this.prefix = prefix;
        this.isEnd = isEnd;
    }
    public char getPrefix(){
        return prefix;
    }
    public void setPrefix(char prefix){
        this.prefix = prefix;
    }

    public HashMap<Character, TrieNode> getChildren(){
        return children;
    }

    public void addChild(TrieNode child){
        children.put(child.getPrefix(), child);
    }

    public void setEnd(Boolean isEnd){
        this.isEnd = isEnd;
    }

    public boolean isEnd() {
        return isEnd;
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