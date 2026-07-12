public class GPTCloneBench  {

public static boolean containsLoop (Node root)  {
	
    if (root == null) return false;
		
    Node slow = root, fast = root;
		
    int clicked = 0, limit = 2;
		
    while (fast.next != null)  {
		
        fast = fast.next;
			
        clicked ++;
			
        if (slow == fast) return true;
			
        if (clicked == limit)  {
			
            clicked = 0;
				
            limit <<= 1;
				
            slow = fast;
				
        
			}
    
		}
    return false;
		

	}


}