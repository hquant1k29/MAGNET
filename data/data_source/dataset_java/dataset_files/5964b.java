public class GPTCloneBench  {

public static boolean hasLoop (Node root)  {
	
    if (root == null) return false;
		
    Node slow = root, fast = root;
		
 
    while (fast.next != null)  {
		
        fast = fast.next;
			
        if (slow == fast) return true;
			
 
        if (slow == fast.next)  {
			
            slow = fast;
				 
        
			}
    
		}
    return false;
		

	}


}