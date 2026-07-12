public class GPTCloneBench  {

 public static boolean hasLoop(Node root)  {
	
    if (root == null) return false;
		
    Node slow = root;
		
    Node fast = root;
		    while (fast.next != null && fast.next.next != null)  {
		 
        slow = slow.next;
			
        fast = fast.next.next;
			
        if (slow == fast)  {
			
            return true;
				
        
			} 
    
		}
    return false;
		

	}


}