class OOPLinkedListElement {
    private int value;
    private OOPLinkedListElement next = null;

    OOPLinkedListElement(int value, OOPLinkedListElement next) {
        this.value = value;
        this.next = next;
    } 
    int getValue() {return this.value;}
    void setValue(int value) {this.value = value;}
    OOPLinkedListElement getNext() {return this.next;}
    void setNext(OOPLinkedListElement next) {this.next = next;}
}

interface OOPList {
    void setHead(OOPLinkedListElement head);
    OOPLinkedListElement getHead();
    void addHead(int value);
    void removeHead();
    int queryHead();
    int listLength();  
}

class OOPLinkedList implements OOPList{
    private OOPLinkedListElement head;
    public OOPLinkedList(OOPLinkedListElement head){
        this.head = head;
    }
    public OOPLinkedListElement getHead() {return this.head;}
    @Override
    public void setHead(OOPLinkedListElement head) {this.head = head;}
    @Override
    public void addHead(int value) {
        this.head = new OOPLinkedListElement(value, this.head);
    }
    @Override
    public void removeHead(){
        this.head = this.head.getNext();
    }
    @Override
    public int queryHead(){
        return this.head.getValue();
    }
    @Override  
    public int listLength(){
        return countLength(this.head);
    }
    private int countLength(OOPLinkedListElement current){
                if (current == null){
            return 0;
        } else {
            return 1 + countLength(current.getNext());
        }
    }
}