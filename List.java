class node{
    int data;
    node next;
    public node(int value){
        this.data = value;
        this.next = null;
    }
}

class LinkedList{
    node head;

    public LinkedList() {
        head = null;
    }

    void InsertElement(int x){
        if(head == null){
            head = new node(x);
            return;
        }
    
        node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
    
        temp.next = new node(x);
    }
    

    int deleteAtBegning(){
        // first check that list is empty or not
        if(head == null){
            System.out.println("List is empty");
            return 0;
        }
        
        // delete the node
        node temp = head;
        int x = temp.data;
        head = head.next;
        // delete temp;

        // System.out.println(x+" is deleted from list");
        return x;
    }
    
    void display(){
        node temp = head;
        while(temp != null)
        {
           System.out.print(temp.data+"->");
           temp = temp.next;
        }
        System.out.print("null");
    }
}

public class List {
    public static void main(String[] args) {
        LinkedList ob = new LinkedList();
        ob.InsertElement(2);
        ob.InsertElement(4);
        ob.InsertElement(6);
        ob.InsertElement(8);
        ob.InsertElement(10);
        // ob.deleteAtBegning();
        ob.display();
    }
}
