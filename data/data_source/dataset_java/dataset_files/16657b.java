public class GPTCloneBench  {

public static boolean hasLoop(Node root)  {
	
    Node fast = root;
		
    Node slow = root;
		
    while (fast != null && fast.next != null)  {
		
        slow = slow.next;
			
        fast = fast.next.next;
			
        if (fast == slow)  {
			
            return true;
				
        
			}
    
		}
    return false;
		

	}


}