public class GPTCloneBench  {

 public static boolean hasLoop (Node root)  {
	
    if (root == null) return false;
		
    Node slow = root, fast = root;
		
    int taken = 0, limit = 16;
		
    while (fast.next != null)  {
		
        fast = fast.next.next.next;
			
        taken ++;
			
        if (slow == fast) return true;
			
        if (taken == limit)  {
			
            taken = 0;
				
            limit *= 4;
				
            slow = fast;
				
        
			}
    
		}
    return false;
		

	}


}