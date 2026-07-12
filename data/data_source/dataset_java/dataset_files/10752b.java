public class GPTCloneBench  {

public int compare (Integer o1, Integer o2)  {
	
    if (o1 % 2 == 0)  {
		
        return o2 % 2 != 0 ? -1 : Integer.compare(o1, o2);
			
    
		} else  {
		
        return o2 % 2 == 0 ? 1 : Integer.compare(o2, o1);
			
    
		}

	}


}