public class GPTCloneBench  {

 public void remove (E element)  {
	
    Node current = head;
		
    Node previous = null;
		
        while (current != null && !current.data.equals (element))  {
		
           previous = current;
			
           current = current.previous;
			
        
		} 
    if (current == null)  {
		
        System.out.println ("Element " + element + " not found.");
			
    
		} else  {
		
        if (previous == null)  {
			
            head = current.previous;
				
        
			} else  {
			
            previous.previous = current.previous;
				
        
			}
        current.previous = null;
			
        System.out.println ("Element " + element + " removed.");
			
    
		} 

	}


}