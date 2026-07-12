public class GPTCloneBench  {

  public Key secondMaxKey()  {
	
    int size = size();
		
    if (size < 2)  {
		
        return null;
			
    
		}    Node max = first;
		
    Node second = first.next;
		
    int results = first.key.compareTo(second.key);
		    if (results < 0)  {
		
        Node temp = max;
			
        max = second;
			
        second = temp;
			
    
		}    Node current = second.next;
		
    while (current != null)  {
		
        Node temp = current;
			
        int res = temp.key.compareTo(max.key);
			
        if  (res > 0)  {
			
            second = max;
				
            max = temp;
				
        
			} else if (temp.key.compareTo(second.key) > 0 && temp.key.compareTo(max.key) < 0 )  {
			
            second = temp;
				
        
			}
        current = current.next;
			
    
		}
    return second.key;
		

	}


}