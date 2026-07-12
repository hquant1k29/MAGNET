public class GPTCloneBench  {

public static boolean hasLoop (Node root)  {
	
    if (root == null) 
        return false;
		    Node oneMove = root, twoMove = root;
		
    while (twoMove.next != null && twoMove.next.next != null)  {
		
        oneMove = oneMove.next;
			
        twoMove = twoMove.next.next;
			
        if (oneMove == twoMove) 
            return true;
			
    
		}
    return false;
		

	}

}