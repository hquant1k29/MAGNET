public class GPTCloneBench  {

public static boolean hasLoop(Node root)  {
	
    if (root == null) return false;
		    Node slow = root, fast = root;
		    while (fast != null && fast.next != null)  {
		
        slow = slow.next;
			
        fast = fast.next.next;
			
        if (slow.equals(fast))  {
			
            return true;
				
        
			}
    
		}
    return false;
		

	}


}