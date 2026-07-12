public class GPTCloneBench  {

public static boolean hasCycle (Node root)  {
	
    if (root == null) return false;
		
    Node slow = root, fast = root;
		
    int ticked = 0, boundary = 2;
		
    while (fast.next != null)  {
		
        fast = fast.next;
			
        ticked ++;
			
        if (slow == fast) return true;
			
        if (ticked == boundary)  {
			
            ticked = 0;
				
            boundary <<= 1;
				
            slow = fast;
				
        
			}
    
		}
    return false;
		

	}


}