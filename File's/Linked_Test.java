class Node {
 int data;
 Node next;
 Node(int value) {
 this.data = value;
 this.next = null;
 }
 }
 class LinkedList {
 Node head;
 LinkedList(){
 head = null;
 }
 void createList(int data)
 {
	 if(head == null)
     head = new Node(data);
 }
 void append(int data)
 {
 if(head == null)
 {
 head = new Node(data);
 return;
 }
 else {
 Node temp = head;
 while(temp.next != null)
 {
 temp = temp.next;
 }
 temp.next = new Node(data);
 }
 }
 void delete_end(){
 if(head == null)
 return;
 Node prev = null;
 Node curr = head;
 while(curr.next != null)
 {
 prev = curr;
 curr = curr.next;
 }
 prev.next = null;
 // head = temp;
 }
 void display(){
 Node temp = head;
 while(temp != null)
 {
 System.out.print(temp.data + " -> ");
 temp = temp.next;
 }
 System.out.println("null");
 }
 }
 class Linked_Test {
 public static void main(String[] args) {
LinkedList l1 = new LinkedList();
l1.display();
 l1.createList(20);
 l1.append(40);
 l1.append(60);
 l1.append(80);
 l1.append(100);
 l1.display();
 l1.delete_end();
 l1.delete_end();
 l1.display();
 }
 }