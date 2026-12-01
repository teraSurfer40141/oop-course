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
class OOPLinkedList {
    private OOPLinkedListElement head;
    OOPLinkedList(OOPLinkedListElement head){
        this.head = head;
    }
    OOPLinkedListElement getHead() {return this.head;}
    void setHead(OOPLinkedListElement head) {this.head = head;}
    void addHead(int value) {
        this.head = new OOPLinkedListElement(value, this.head);
    }
    void removeHead(){
        this.head = this.head.getNext();
    }
    int queryHead(){
        return this.head.getValue();
    }

    int listLength(){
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