public class GPTCloneBench  {

public static boolean hasLoop (Node root)  {
	
    if (root == null) 
        return false;
		    Node fast = root, slow = root;
		
    while (fast.next != null && slow != null && fast != null)  {
		
        fast = fast.next.next;
			
        slow = slow.next;
			
        if (fast == slow) 
            return true;
			
    
		}
    return false;
		

	}


}