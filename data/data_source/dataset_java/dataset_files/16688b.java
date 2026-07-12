public class GPTCloneBench  {

public static boolean hasLoop (Node root)  {
	
    if (root == null) return false;
		
    Node slow = root, fast = root;
		
    do  {
		
        slow = slow.next;
			
        fast = fast.next;
			
        if (fast != null) fast = fast.next;
			
    
		} while (slow != null && fast != null && slow != fast);
		
    return slow == fast;
		

	}


}