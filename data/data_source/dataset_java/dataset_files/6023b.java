public class GPTCloneBench  {

public boolean equals (Object obj)  {
	
    if (obj == null)  {
		
        return false;
			
    
		}
    if (!(obj instanceof CircularList < ? >))  {
		
        return false;
			
    
		}
    CircularList < ? > that = (CircularList < ? >) obj;
		
    Element < ? > first0 = first;
		
    Element < ? > first1 = that.first;
		
    Element < ? > current0 = first0, current1 = first1;
		
    while (true)  {
		
        if (!equalSequence (current0, current0, current1, current1))  {
			
            return false;
				
        
			}
        current1 = current1.next;
			
        if (current1 == first1)  {
			
            break;
				
        
			}
    
		}
    return true;
		

	}


}