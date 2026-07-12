public class GPTCloneBench  {

public static boolean hasLoop (Node root)  {
	
    if (root == null) return false;
		
    Node turtle = root, hare = root;
		
    while (hare != null && hare.next != null)  {
		
        turtle = turtle.next;
			
        hare = hare.next.next;
			
        if (turtle == hare) return true;
			
    
		}
    return false;
		

	}


}