public class GPTCloneBench  {

public static boolean hasLoop (Node root)  {
	
    if (root == null) return false;
		
    Node slow = root, fast = root;
		
    int taken = 0;
		
 
    while (fast.next != null)  {
		
        taken ++;
			
        fast = fast.next;
			
        if (slow == fast) return true;
			
        if (taken == 2)  {
			
            taken = 0;
				
            slow = fast;
				 
        
			}
    
		}
    return false;
		

	}


}