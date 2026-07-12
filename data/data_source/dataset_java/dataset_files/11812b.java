public class GPTCloneBench  {

public static boolean hasLoop(Node root)  {
	
    Node temp = new Node();
		
    while (root != null)  {
		
        if (root.next == temp) return true;
			
        Node nextNode = root.next;
			
        root.next = temp;
			
        root = nextNode;
			
    
		}
    return false;
		

	}


}