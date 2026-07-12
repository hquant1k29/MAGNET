public class GPTCloneBench  {

  public Key secondMaxKey()  {
	
    int size = size();
		
    if (size < 2)  {
		
        return null;
			
    
		}
    Node max = first;
		
    Node second = first.next;
		
    if(max.key.compareTo(second.key) < 0)  {
		
        Node temp = max;
			
        max = second;
			
        second = temp;
			
    
		}
    for (Node x = second.next;
		 x!=null;
		 x = x.next) {
		
        if (x.key.compareTo(max.key) > 0)  {
			
            second = max;
				
            max = x;
				
        
			} else if(x.key.compareTo(second.key) > 0 && (x.key.compareTo(max.key) < 0))  {
			
            second = x;
				
        
			}
    
		}
    return second.key;
		

	}


}