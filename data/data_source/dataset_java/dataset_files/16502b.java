public class GPTCloneBench  {

public int compare (Integer o1, Integer o2)  {
	
    if (o1 % 2 == o2 % 2)  {
		
        return Integer.compare(o1, o2);
			
    
		} else  {
		
        return (o1 % 2 == 0) ? -1 : 1;
			
    
		}

	}


}