public class GPTCloneBench  {

public K remove()  {
	
    if (head == null) return null;
		
    K val = head.value;
		
    head = (head.next != null) ? head.next : null;
		
    if (head != null) head.prev = null;
		
    else tail = null;
		
    return val;
		

	}


}