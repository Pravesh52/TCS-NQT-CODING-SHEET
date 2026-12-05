// package Linkedlist;

public class Reverse {
    class Node{
        int data;
        Node next;

        Node(int data){
            this.data=data;
            this.next=null;
        }

    }
    Node head;
    void insert(int data){
        Node newnode=new Node(data);

        if(head==null){
            head=newnode;
            return;
        }

        Node temp=head;

        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=newnode;
    }
    void print(){
        if(head==null){
            System.out.println("list is empty");
            return;
        }
        Node temp=head;

        while(temp!=null){
            System.out.print(temp.data+" -> ");
            temp=temp.next;
        }
        System.out.println("null");
    }

    void reverse(){
        if(head==null){
            System.out.println("list empty");
            return;
        }
        Node prev=null;
        Node curr=head;

        // Node head=curr;

        while(curr!=null){
            Node next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        head=prev;
    }
    // insert at pos

    void insertatpos(int pos,int data){
        Node newnode=new Node(data);
        if(head==null){
            return;
        }

        if(pos<1){
            System.out.println("wrong pos");
            return;
        }

        if(pos==1){
            newnode.next=head;
            head=newnode;
            return;
        }

        Node temp=head;

        for(int i=0;i<pos-1 && temp!=null;i++){
            temp=temp.next;
        }
        newnode.next=temp.next;
        temp.next=newnode;
    }

    void insertatbeg(int data){
        Node newnode=new Node(data);
        if(head==null){
            head=newnode;
            return;
        }
        
        newnode.next=head;
        head=newnode;
       
    }

    void insertatlast(int data){
        Node newnode=new Node(data);
        if(head==null){
            head=newnode;
            return;
        }

        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=newnode;

    }


    public static void main(String[] args) {
        Reverse list=new Reverse();
        list.insert(10);
        list.insert(20);
        list.insert(30);
        list.insert(40);
        

        list.print();
        // list.reverse();
        // list.print();

        // list.insertatpos(2, 50);
        // list.print();

        // list.insertatbeg(50);
        // list.print();

        list.insertatlast(50);
        list.print();


    }
}
