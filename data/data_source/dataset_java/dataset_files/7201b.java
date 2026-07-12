public class GPTCloneBench  {

 public static boolean hasLoop (Node root) 
 {
	
    if (root == null) 
        return false;
		    int taken = 0;
		
    int limit = 2;
		    Node slow = root;
		
    Node fast = root;
		    while (true)
     {
		
        fast = fast.next;
			
        taken++;
			        if (slow == fast) 
            return true;
			        if (taken == limit)
         {
			
            taken = 0;
				
            limit *= 2;
				
            slow = fast;
				
        
			}        if (fast == null)
            break;
			
    
		}
    
    return false;
		

	}


}