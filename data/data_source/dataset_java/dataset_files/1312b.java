public class GPTCloneBench  {

public static boolean hasLoop2 (Node root)  {
	
    if (root == null) return false;
		
    Node slow = root, fast = root.next;
		
    int taken = 0, limit = 2;
		
    while (fast != null)  {
		
        taken ++;
			
        if (slow == fast) return true;
			
        if (taken == limit)  {
			
            taken = 0;
				
            limit <<= 1;
				
            slow = fast;
				
        
			}
        fast = fast.next;
			
    
		}
    return false;
		

	}


}