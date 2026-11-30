package node;

public class SinglyLinkedListDemo 
{

	public static void main(String[] args) 
	{
		SinglyLinkedList list = new SinglyLinkedList();
		
		Node A = new Node(10);
		Node B = new Node(20);
		Node C = new Node(30);
		Node D = new Node(40);
		Node E = new Node(50);
		
		list.append(A);
		list.append(B);
		list.prepend(C);
		list.insertAfter(A,  D);
		list.insertAfter(B, E);
		
		list.printList();
		
		list.removeAfter(A);
		list.printList();
	}

}
