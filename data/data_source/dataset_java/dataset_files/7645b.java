public class GPTCloneBench  {

 public static boolean hasLoop (Node root) 
 {
	
    if (root == null) 
        return false;
		    int taken = 0;
		
    int limit = 4;
		    Node slow = root;
		
    Node fast = root;
		    while (fast.next != null)
     {
		
        fast = fast.next;
			
        taken++;
			        if (slow == fast) 
            return true;
			        if (taken == limit)
         {
			
            taken = 0;
				
            limit *= 4;
				
            slow = fast;
				
        
			}
    
		}
    
    return false;
		

	}


}