public class GPTCloneBench  {

public static boolean hasLoop (Node root)  {
	
    if (root == null || root.next == null) 
        return false;
		
    Node slowPointer = root;
		
    Node fastPointer = root;
		    while (slowPointer.next != null && fastPointer.next != null && fastPointer.next.next != null)  {
		
        slowPointer = slowPointer.next;
			
        fastPointer = fastPointer.next.next;
			
        if (slowPointer == fastPointer) 
            return true;
			
    
		}
    return false;
		

	}


}