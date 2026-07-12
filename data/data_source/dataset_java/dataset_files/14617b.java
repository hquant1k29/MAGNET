public class GPTCloneBench  {

  public Key secondMaxKey ()  {
	
    if (size () < 2)  {
		
        return null;
			
    
		}    Node max = first;
		
    Node second = first.next;
		
    int results = first.key.compareTo(second.key);
		    if (results < 0)  {
		
        Node temp = max;
			
        max = second;
			
        second = temp;
			
    
		}    while (second.next != null)  {
		
        Node temp = second.next;
			
        int res = temp.key.compareTo(max.key);
			
        if  (res > 0)  {
			
            second = max;
				
            max = temp;
				
        
			} else if (temp.key.compareTo(second.key) > 0 && temp.key.compareTo(max.key) < 0 )  {
			
            second = temp;
				
        
			}
        second = second.next;
			
    
		}    return second.key;
		

	}


}