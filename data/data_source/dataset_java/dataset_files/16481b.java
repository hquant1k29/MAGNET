public class GPTCloneBench  {

public static boolean hasLoop (Node root)  {
	
    if (root == null) return false;
		
    Node slow = root, fast = root.next;
		
    while (slow != fast)  {
		
        if (fast == null || fast.next == null) return false;
			
        slow = slow.next;
			
        fast = fast.next.next;
			
    
		}
    return true;
		

	}


}