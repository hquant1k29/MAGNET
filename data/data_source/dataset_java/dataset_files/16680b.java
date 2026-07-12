public class GPTCloneBench  {

 
public int solution (int X, int [] A)  {
	
    int length = A.length;
		
    int result = -1;
		 
    if (X <= length)  {
		 
        boolean[] filled = new boolean[X];
			 
        int numberFilled = 0;
			 
        for (int i = 0;
			 i < length;
			 i++)  {
			 
            int index = A[i] - 1;
				 
            if (!filled[index])  {
				 
                filled[index] = true;
					 
                numberFilled++;
					 
            
				} 
            if (numberFilled == X)  {
				 
                result = i;
					 
                break;
					 
            
				} 
        
			} 
    
		} 
    return result;
		

	}


}