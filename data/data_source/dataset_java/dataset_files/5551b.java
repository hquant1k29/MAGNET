public class GPTCloneBench  {

public int compare (Integer o1, Integer o2)  {
	
    boolean o1IsEven = o1 % 2 == 0;
		
    boolean o2IsEven = o2 % 2 == 0;
		
    if (o1IsEven && o2IsEven)  {
		
        if (o1 < o2) return -1;
			
        else return 1;
			
    
		} else if (!o1IsEven && !o2IsEven)  {
		
        if (o1 < o2) return 1;
			
        else return -1;
			
    
		} else if (o1IsEven && !o2IsEven)  {
		
        return - 1;
			
    
		} else  {
		
        return 1;
			
    
		}

	}


}