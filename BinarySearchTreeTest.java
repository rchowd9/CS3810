import java.util.Scanner;
import java.io.File;
import java.io.IOException;

public class BinarySearchTreeTest {
	
	private static final int SEARCH = 1;
	private static final int INSERT = 2;
	private static final int REMOVE = 3;
	private static final int HEIGHT = 4;
	private static final int PREORDER = 5;
	private static final int INORDER = 6;
	private static final int POSTORDER = 7;
	private static final int LEVELORDER = 8;
	private static final int MINIMUM = 9;
	private static final int MAXIMUM = 10;
	private static final int PREDECESSOR = 11;
	private static final int SUCCESSOR = 12;
	private static final int MIRROR = 13;
	
	public static void main(String[] args) throws IOException
	{
	   
	  File file = new File("HW6/in2.txt"); // to run the code on in2.txt change the file name here
      Scanner scnr = new Scanner(file);
      
      BinarySearchTree tree = new BinarySearchTree();
      
      // read the number of nodes N
      int N = scnr.nextInt();
      
      // read the node key values and insert into the tree1
      for(int i = 0; i < N; i++) {
    	  	int key = scnr.nextInt();
    	  	tree.insert(new Node(key));
      }
      System.out.println("Initial BST: ");
      System.out.println(BSTPrint.treeToString(tree.getRoot()));
	  System.out.println();
	  scnr.nextLine();
      
      // read the commands
      while(scnr.hasNext()) {
    	  	String command = scnr.nextLine();
    	  	String[] comm = command.split(" ");
    	  	int commandCode = Integer.parseInt(comm[0]);
    	  	switch(commandCode) {
    	  		case SEARCH:
    	  			int desiredKey = Integer.parseInt(comm[1]);
    	  			Node ret = tree.search(desiredKey);
    	  			if(ret != null)
    	  				System.out.println("search(" + desiredKey + "): " + ret.key);
    	  			else
    	  				System.out.println("key is not found");
    	  			break;
    	  		case INSERT:
    	  			desiredKey = Integer.parseInt(comm[1]);
    	  			tree.insert(new Node(desiredKey));
    	  			System.out.println("insert(new Node(" + desiredKey + ")): ");
    	  			System.out.println(BSTPrint.treeToString(tree.getRoot()));
    	  			System.out.println();
    	  			break;
    	  		case REMOVE:
    	  			desiredKey = Integer.parseInt(comm[1]);
    	  			boolean success = tree.remove(desiredKey);
    	  			System.out.println("remove(" + desiredKey + "): ");
    	  			if(success) {
    	  				System.out.println(BSTPrint.treeToString(tree.getRoot()));
        	  			System.out.println();
    	  			} else {
    	  				System.out.println("key to be removed is not found");
    	  			}
    	  			break;
    	  		case HEIGHT:
    	  			int hei = tree.height(tree.getRoot());
    	  			System.out.println("height(root): " + hei);
    	  			break;
    	  		case PREORDER:
    	  			System.out.println("preorder(root):");
    	  			tree.preorder(tree.getRoot());
    	  			System.out.println();
    	  			break;
    	  		case INORDER:
    	  			System.out.println("inorder(root):");
    	  			tree.inorder(tree.getRoot());
    	  			System.out.println();
    	  			break;
    	  		case POSTORDER:
    	  			System.out.println("postorder(root):");
    	  			tree.postorder(tree.getRoot());
    	  			System.out.println();
    	  			break;
    	  		case LEVELORDER:
    	  			System.out.println("levelorder(root):");
    	  			tree.levelorder(tree.getRoot());
    	  			System.out.println();
    	  			break;
    	  		case MINIMUM:
    	  			int min = tree.minimum();
    	  			System.out.println("minimum(): " + min);
    	  			break;
    	  		case MAXIMUM:
    	  			int max = tree.maximum();
    	  			System.out.println("maximum(): " + max);
    	  			break;
    	  		case PREDECESSOR:
    	  			desiredKey = Integer.parseInt(comm[1]);
    	  			Node temp = tree.search(desiredKey);
    	  			System.out.print("predecessor(new Node("+ desiredKey + ")): ");
    	  			if(temp != null) {
    	  				Node pred = tree.predecessor(temp);
    	  				if(pred != null)
    	  					System.out.println(pred.key);
    	  				else 
    	  					System.out.println("no predecessor");
    	  			} else {
    	  				System.out.println("The input node is not in the BST");
    	  			}
    	  				    	  			
    	  			break;
    	  		case SUCCESSOR:
    	  			desiredKey = Integer.parseInt(comm[1]);
    	  			temp = tree.search(desiredKey);
    	  			System.out.print("successor(new Node("+ desiredKey + ")): ");
    	  			if(temp != null) {
    	  				Node suc = tree.successor(temp);
    	  				if(suc != null)
    	  					System.out.println(suc.key);
    	  				else
    	  					System.out.println("No successor");
    	  			} else {
    	  				System.out.println("The input node is not in the BST");
    	  			}
    	  			break;
    	  		case MIRROR:
    	  			System.out.println("mirror():");
    	  			tree.mirror();
    	  			System.out.println(BSTPrint.treeToString(tree.getRoot()));
    	  			System.out.println();
    	  			break;
    	  		default:
    	  			System.out.println("Not a vaid command");
    	  			
    	  	}
    	  	
      }
   }
}

