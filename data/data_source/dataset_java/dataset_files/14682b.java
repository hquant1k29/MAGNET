public class GPTCloneBench  {

public static boolean hasLoop(Node root)  {
	
    Node slow = root;
		
    Node fast = root;
		
    while (fast != null && fast.next != null)  {
		
        slow = slow.next;
			
        fast = fast.next.next;
			
        if (slow.equals(fast))  {
			
            return true;
				
        
			}
    
		}
    return false;
		

	}


}