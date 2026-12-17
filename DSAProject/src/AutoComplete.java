import java.util.HashSet;
public class AutoComplete {
    private HashSet<TrieNode> roots = new HashSet<>();
}

class TrieNode{
    private char prefix;
    private HashSet<TrieNode> children;

    public TrieNode(char prefix){
        this.prefix = prefix;
    }
    public char getPrefix(){
        return prefix;
    }
    public void setPrefix(char prefix){
        this.prefix = prefix;
    }

    public HashSet<TrieNode> getChildren(){
        return children;
    }

    public void addChild(TrieNode child){
        children.add(child);
    }

    public boolean equals(TrieNode other){
        return this.prefix == other.prefix;
    }

}