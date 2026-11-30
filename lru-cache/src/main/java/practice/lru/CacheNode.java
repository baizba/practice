package practice.lru;

public class CacheNode {

    private final String key;
    private String value;

    private CacheNode previous;
    private CacheNode next;

    CacheNode(String key, String value) {
        this.key = key;
        this.value = value;
    }

    public String getKey() {
        return key;
    }

    public String getValue() {
        return value;
    }

    public CacheNode getPrevious() {
        return previous;
    }

    public void setPrevious(CacheNode previous) {
        this.previous = previous;
    }

    public CacheNode getNext() {
        return next;
    }

    public void setNext(CacheNode next) {
        this.next = next;
    }

    public void setValue(String value) {
        this.value = value;
    }
}