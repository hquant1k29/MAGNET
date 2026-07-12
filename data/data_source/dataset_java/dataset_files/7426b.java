public class GPTCloneBench  {

 public void remove(E element)  {
	
    Node prev = null;
		
    Node current = head;
		
    while (current != null && !current.data.equals (element))  {
		
        prev = current;
			
        current = current.previous;
			
    
		} 
    if (current == null)  {
		
        System.out.println("Element " + element + " not found.");
			   
    
		} else  {
		
        if (prev == null)  {
			
            head = current.previous;
				
        
			} else  {
			
            prev.previous = current.previous;
				
        
			}
        current.previous = null;
			
        System.out.println("Element " + element + " removed.");
			
    
		}

	}


}