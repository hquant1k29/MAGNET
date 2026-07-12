public class GPTCloneBench  {

 public void remove (E element)  {
	
    Node prev = head;
		
    Node curr = head.previous;
		
    while (curr != null && !curr.data.equals(element))  {
		
        curr = curr.previous;
			
        prev = prev.previous;
			
    
		}
    if (curr == null)  {
		
        System.out.println("Element " + element + " not found.");
			
    
		} else  {
		
        prev.previous = curr.previous;
			
        curr.previous = null;
			
        System.out.println("Element " + element + " removed.");
			
    
		}

	}


}