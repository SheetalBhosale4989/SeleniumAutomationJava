class Node
{
    int data;
    Node node;
    public Node(int data)
    {
        this.data=data;
        this.node=null;
    }
}
public class Linkedlist {
Node head;
public void addnode(int data)
{
    Node newnode= new Node(data);
    if(head==null)
    {
head=newnode;
    }
}

}
