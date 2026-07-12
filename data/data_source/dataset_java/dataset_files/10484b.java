public class GPTCloneBench  {

public static boolean hasLoop (Node root)  {
	
    if (root == null) 
        return false;
		    Node fast = root, slow = root;
		
    while (fast.next != null && fast.next.next != null)  {
		
        slow = slow.next;
			
        fast = fast.next.next;
			        if (fast.equals(slow)) 
            return true;
			
    
		}
    return false;
		

	}


}