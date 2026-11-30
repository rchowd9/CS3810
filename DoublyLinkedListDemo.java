package nodeDL;


public class DoublyLinkedListDemo 
{

	public static void main(String[] args) 
	{
		DoublyLinkedList list = new DoublyLinkedList();
		
		nodeDL A = new nodeDL(10);
		nodeDL B = new nodeDL(20);
		nodeDL C = new nodeDL(30);
		nodeDL D = new nodeDL(40);
		nodeDL E = new nodeDL(50);
		
		list.append(A);
		list.append(B);
		list.prepend(C);
		list.insertAfter(B, D);
		list.insertAfter(A, E);
		
		list.forwardTraversal();
		
		list.remove(A);
		list.forwardTraversal();
		
		list.remove(C);
		list.forwardTraversal();
		
		list.insertBefore(E, A);
		list.insertBefore(D, C);
		list.forwardTraversal();
		
		
		
		
	}

}
