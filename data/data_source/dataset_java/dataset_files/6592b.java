public class GPTCloneBench  {

 public static boolean hasLoop (Node root) 
 {
	
    if (root == null) 
        return false;
		    int taken = 0;
		
    int limit = 6;
		    Node slow = root;
		
    Node fast = root;
		    do
     {
		
        fast = fast.next;
			
        taken++;
			        if (slow == fast) 
            return true;
			        if (taken == limit)
         {
			
            taken = 0;
				
            limit *= 6;
				
            slow = fast;
				
        
			}
    
		} while (fast.next != null);
		
    
    return false;
		

	}


}